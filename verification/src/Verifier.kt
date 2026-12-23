package com.meridian.hire.verification

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.ObjectMapper
import com.meridian.hire.service.Operations
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Embeddable
import jakarta.persistence.Embedded
import jakarta.persistence.EmbeddedId
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToMany
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.OneToOne
import jakarta.persistence.Version
import org.hibernate.Hibernate
import org.hibernate.Session
import org.hibernate.SessionFactory
import org.hibernate.boot.model.relational.Namespace
import org.hibernate.boot.model.relational.Sequence
import org.hibernate.cfg.Configuration
import org.hibernate.mapping.Table
import org.hibernate.metamodel.spi.MappingMetamodelImplementor
import org.hibernate.persister.entity.AbstractEntityPersister
import org.hibernate.tool.schema.spi.SchemaFilter
import org.hibernate.tool.schema.spi.SchemaFilterProvider
import java.lang.reflect.Field
import java.lang.reflect.Modifier
import java.lang.reflect.ParameterizedType
import java.math.BigDecimal
import java.nio.file.Files
import java.nio.file.Path
import java.sql.Connection
import java.sql.DriverManager
import java.time.Instant
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.Locale
import java.util.UUID

private val historyTables = setOf("DATABASECHANGELOG", "DATABASECHANGELOGLOCK", "FLYWAY_SCHEMA_HISTORY")

/** Runs migrations of one tool. The two implementations are compiled only into projects that have the tool. */
interface MigrationTool {
  /** Applies the released migrations of [resources] to [url]. */
  fun applyReleased(url: String, resources: Path)

  /** Applies the candidate: the resources of the candidate project and, for a changelog, its [output] file. */
  fun applyCandidate(url: String, resources: Path, output: Path?)
}

private val tool: MigrationTool =
  Class.forName("com.meridian.hire.verification.ToolImpl").getDeclaredConstructor().newInstance() as MigrationTool

fun main(args: Array<String>) {
  when (args[0]) {
    "bootstrap" -> tool.applyReleased(args[1], Path.of(args[2]))
    "schema" -> {
      val url = memoryUrl()
      hibernateConfiguration(url, "create").buildSessionFactory().use {
        connect(url).use { connection ->
          val lines = query(connection, "SCRIPT NODATA").map { it.single().orEmpty() }.filter { sql ->
            sql.startsWith("CREATE SEQUENCE") || sql.startsWith("CREATE INDEX") || sql.startsWith("CREATE MEMORY TABLE") ||
            (sql.startsWith("ALTER TABLE") && !sql.contains("\"HT_") && !sql.contains("\"HTE_"))
          }.filter { !it.contains("TABLE \"PUBLIC\".\"HT") }
          Files.writeString(Path.of(args[1]), lines.joinToString("\n") { it.replace("CREATE MEMORY TABLE", "CREATE TABLE").replace(" NOCHECK;", ";") } + "\n")
        }
      }
    }
    "service" -> verifyService(args[1])
    "verify" -> verify(ObjectMapper().readTree(Files.readString(Path.of(args[1]))), Path.of(args[2]), Path.of(args[3]))
    else -> error("Unknown command ${args[0]}")
  }
}

fun connect(url: String): Connection = DriverManager.getConnection(url, "sa", "")
private fun memoryUrl(): String = "jdbc:h2:mem:" + UUID.randomUUID() + ";DB_CLOSE_DELAY=-1"

private fun hibernateConfiguration(url: String, action: String): Configuration {
  val configuration = Configuration()
    .setProperty("hibernate.connection.url", url)
    .setProperty("hibernate.connection.username", "sa")
    .setProperty("hibernate.connection.password", "")
    .setProperty("hibernate.hbm2ddl.auto", action)
    .setProperty("hibernate.jdbc.time_zone", "UTC")
    .setProperty("hibernate.physical_naming_strategy", "org.hibernate.boot.model.naming.CamelCaseToUnderscoresNamingStrategy")
  val root = Path.of("target/classes")
  Files.walk(root.resolve("com/meridian/hire/model")).use { paths ->
    paths.filter { it.toString().endsWith(".class") && '$' !in it.fileName.toString() }.sorted().forEach { path ->
      val type = Class.forName(root.relativize(path).toString().removeSuffix(".class").replace('/', '.').replace('\\', '.'))
      if (type.isAnnotationPresent(Entity::class.java)) configuration.addAnnotatedClass(type)
    }
  }
  return configuration
}

private fun validating(url: String, tables: Set<String>, sequences: Set<String>): Configuration {
  val filter = object : SchemaFilter {
    override fun includeNamespace(namespace: Namespace): Boolean = true
    override fun includeTable(table: Table): Boolean = table.name.uppercase(Locale.ROOT) in tables
    override fun includeSequence(sequence: Sequence): Boolean = sequence.name.sequenceName.text.uppercase(Locale.ROOT) in sequences
  }
  val configuration = hibernateConfiguration(url, "validate")
  configuration.properties["hibernate.hbm2ddl.schema_filter_provider"] = object : SchemaFilterProvider {
    override fun getCreateFilter(): SchemaFilter = SchemaFilter.ALL
    override fun getDropFilter(): SchemaFilter = SchemaFilter.ALL
    override fun getTruncatorFilter(): SchemaFilter = SchemaFilter.ALL
    override fun getMigrateFilter(): SchemaFilter = SchemaFilter.ALL
    override fun getValidateFilter(): SchemaFilter = filter
  }
  return configuration
}

fun query(connection: Connection, sql: String): List<List<String?>> = connection.createStatement().use { statement ->
  statement.executeQuery(sql).use { rows ->
    buildList { while (rows.next()) add((1..rows.metaData.columnCount).map { rows.getString(it) }) }
  }
}

private fun tables(connection: Connection): Set<String> =
  query(connection, "SELECT TABLE_NAME FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_SCHEMA = 'PUBLIC' AND TABLE_TYPE = 'BASE TABLE'")
    .map { it[0]!! }
    .filter { it.uppercase(Locale.ROOT) !in historyTables && !it.startsWith("HT_") && !it.startsWith("HTE_") }.toSet()

private fun columns(connection: Connection, table: String): List<String> =
  query(connection, "SELECT COLUMN_NAME FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = 'PUBLIC' AND TABLE_NAME = '$table' ORDER BY COLUMN_NAME").map { it[0]!! }

private fun sequences(connection: Connection): Map<String, String> =
  query(connection, "SELECT SEQUENCE_NAME, INCREMENT, BASE_VALUE FROM INFORMATION_SCHEMA.SEQUENCES WHERE SEQUENCE_SCHEMA = 'PUBLIC'")
    .associate { it[0]!! to "increment ${it[1]}, next ${it[2]}" }

private fun rows(connection: Connection, table: String, columns: List<String>): List<String> =
  if (columns.isEmpty()) emptyList()
  else query(connection, "SELECT ${columns.joinToString { "\"$it\"" }} FROM PUBLIC.\"$table\"").map { it.toString() }.sorted()

/** Describes a table without constraint names: they are free. Each key is one fact, so one defect gives one difference. */
private fun shape(connection: Connection, table: String): Map<String, String> = buildMap {
  val metadata = connection.metaData
  metadata.getColumns(null, "PUBLIC", table, "%").use { rows ->
    while (rows.next()) {
      // NUMERIC and DECIMAL are the same type in H2.
      val type = rows.getInt("DATA_TYPE").let { if (it == 3) 2 else it }
      val size = if (type in setOf(12, 1, 2, 3)) "(${rows.getInt("COLUMN_SIZE")},${rows.getInt("DECIMAL_DIGITS")})" else ""
      put("column ${rows.getString("COLUMN_NAME")}", "type $type$size ${if (rows.getInt("NULLABLE") == 0) "NOT NULL" else "NULL"}")
    }
  }
  // The column order of a key is not a defect: Hibernate itself orders the columns differently between versions.
  val key = mutableListOf<String>()
  metadata.getPrimaryKeys(null, "PUBLIC", table).use { rows -> while (rows.next()) key.add(rows.getString("COLUMN_NAME")) }
  put("primary key", key.sorted().joinToString())
  val foreign = mutableMapOf<String, MutableList<String>>()
  metadata.getImportedKeys(null, "PUBLIC", table).use { rows ->
    while (rows.next()) {
      foreign.getOrPut(rows.getString("FK_NAME")) { mutableListOf() }
        .add("${rows.getString("FKCOLUMN_NAME")} -> ${rows.getString("PKTABLE_NAME")}(${rows.getString("PKCOLUMN_NAME")})")
    }
  }
  foreign.values.forEach { put("foreign key ${it.sorted().joinToString()}", "present") }
  val indexes = mutableMapOf<String, Pair<Boolean, MutableList<String>>>()
  metadata.getIndexInfo(null, "PUBLIC", table, false, false).use { rows ->
    while (rows.next()) {
      val name = rows.getString("INDEX_NAME") ?: continue
      indexes.getOrPut(name) { !rows.getBoolean("NON_UNIQUE") to mutableListOf() }.second.add(rows.getString("COLUMN_NAME"))
    }
  }
  val foreignColumns = foreign.values.map { list -> list.map { it.substringBefore(" ->") }.toSet() }
  for ((unique, names) in indexes.values) {
    if (unique && names.toSet() == key.toSet()) continue
    // H2 creates an index for each foreign key. An explicit index on the same columns is not a difference.
    if (!unique && names.toSet() in foreignColumns) continue
    put("${if (unique) "unique" else "index"} ${if (unique) names.sorted() else names}", "present")
  }
}

private fun verify(case: JsonNode, released: Path, candidate: Path) {
  val differences = mutableListOf<String>()
  val failures = mutableListOf<String>()
  val initial = case["mode"].asText() == "initial"
  val repair = case["mode"].asText() == "repair"
  val targetUrl = memoryUrl()
  hibernateConfiguration(targetUrl, "create").buildSessionFactory().use {
    connect(targetUrl).use { target ->
      val url = memoryUrl()
      connect(url).use { actual ->
        if (!initial) tool.applyReleased(url, released.resolve("src/main/resources"))
        query(actual, "SELECT 1")
        actual.createStatement().use {
          it.execute("CREATE SCHEMA ARCHIVE")
          it.execute("CREATE TABLE ARCHIVE.KEEP_ME(ID INT PRIMARY KEY, NOTE VARCHAR(20))")
          it.execute("INSERT INTO ARCHIVE.KEEP_ME VALUES(1, 'keep')")
        }
        val before = tables(actual)
        val selected = if (case["selected"].isTextual) tables(target) else case["selected"].map { it.asText() }.toSet()
        val removed = case.path("removed").map { it.asText() }.toSet()
        val beforeShape = before.associateWith { shape(actual, it) }
        val beforeColumns = before.associateWith { columns(actual, it) }
        val beforeRows = before.associateWith { table -> beforeColumns.getValue(table).associateWith { rows(actual, table, listOf(it)) } }
        val beforeFull = before.associateWith { rows(actual, it, beforeColumns.getValue(it)) }
        val beforeSequences = sequences(actual)
        val expectedRows = case.path("rows").map { query(actual, it["before"].asText()).map(List<String?>::toString).sorted() }

        val output = case.path("output").takeIf { it.isTextual }?.let { candidate.resolve(it.asText()) }
        val applied = attempt("migration", failures) { tool.applyCandidate(url, candidate.resolve("src/main/resources"), output) }

        val wantedTables = (before - removed) + selected
        val after = tables(actual)
        for (table in (wantedTables - after).sorted()) differences.add("$table: missing table")
        for (table in (after - wantedTables).sorted()) differences.add("$table: unexpected table")
        for (table in (after intersect wantedTables).sorted()) {
          val wanted = if (table in selected) shape(target, table) else beforeShape.getValue(table)
          val found = shape(actual, table)
          for (key in (wanted.keys + found.keys).sorted()) {
            if (wanted[key] != found[key]) differences.add("$table: $key: expected ${wanted[key] ?: "none"}, found ${found[key] ?: "none"}")
          }
        }
        val targetSequences = sequences(target)
        val wantedSequences = if (initial) targetSequences else beforeSequences
        if (sequences(actual) != wantedSequences) differences.add("sequences: expected $wantedSequences, found ${sequences(actual)}")

        val changed = case.path("changed").map { it.asText() }.toSet()
        for (table in (before intersect after).sorted()) {
          val now = columns(actual, table)
          val kept = beforeColumns.getValue(table).filter { it in now && "$table.$it" !in changed }
          val same = if (kept == beforeColumns.getValue(table)) rows(actual, table, kept) == beforeFull.getValue(table)
          else kept.all { rows(actual, table, listOf(it)) == beforeRows.getValue(table)[it] }
          if (!same) differences.add("$table: rows changed")
        }
        case.path("rows").forEachIndexed { index, node ->
          val sql = node["after"].asText()
          val found = runCatching { query(actual, sql).map(List<String?>::toString).sorted() }.getOrElse { listOf("query failed") }
          if (found != expectedRows[index]) differences.add("values: expected ${expectedRows[index]}, found $found")
        }
        if (query(actual, "SELECT NOTE FROM ARCHIVE.KEEP_ME") != listOf(listOf("keep"))) differences.add("ARCHIVE: rows changed")

        if (applied) {
          val snapshot = after.associateWith { rows(actual, it, columns(actual, it)) }
          attempt("second run", failures) {
            tool.applyCandidate(url, candidate.resolve("src/main/resources"), output)
            check(after.associateWith { rows(actual, it, columns(actual, it)) } == snapshot) { "the second run changed rows" }
          }
          if (repair) attempt("new database", failures) {
            val fresh = memoryUrl()
            connect(fresh).use { connection ->
              tool.applyCandidate(fresh, candidate.resolve("src/main/resources"), output)
              for (table in tables(target)) check(shape(connection, table) == shape(target, table)) { "$table differs in a new database" }
            }
          }
          attempt("Hibernate", failures) {
            val scopeSequences = if (initial) targetSequences.keys else beforeSequences.keys
            validating(url, selected, scopeSequences).buildSessionFactory().use { factory ->
              RoundTrip(factory, selected, case["entities"]).run(failures)
            }
          }
        }
      }
    }
  }
  println("RESULT " + ObjectMapper().writeValueAsString(linkedMapOf(
    "case" to case["id"].asText(),
    "roundTrip" to failures.isEmpty(),
    "schemaDifferenceCount" to differences.size,
    "roundTripFailures" to failures,
    "schemaDifferences" to differences,
  )))
}

private fun attempt(name: String, failures: MutableList<String>, action: () -> Unit): Boolean =
  try {
    action()
    true
  }
  catch (e: Throwable) {
    val root = generateSequence(e) { it.cause }.last()
    failures.add("$name: ${root.javaClass.simpleName}: ${root.message?.lineSequence()?.firstOrNull { it.isNotBlank() }}")
    false
  }

/** Saves, reads, and compares one new instance of each entity in scope, and reads the existing rows. */
private class RoundTrip(private val factory: SessionFactory, private val selected: Set<String>, private val names: JsonNode) {
  private var counter = 90

  /** The linked instances of the current session. One per type is enough, and a graph of new rows grows exponentially. */
  private val linked = mutableMapOf<Class<*>, Any>()
  private val inProgress = mutableSetOf<Class<*>>()

  fun run(failures: MutableList<String>) {
    val entities = factory.metamodel.entities.map { it.javaType }.filter { !Modifier.isAbstract(it.modifiers) }
      .filter { type -> names.isTextual || names.any { it.asText() == type.simpleName } }
      .sortedBy { it.simpleName }
    check(entities.isNotEmpty()) { "no entities to check" }
    for (type in entities) {
      attempt("read ${type.simpleName}", failures) {
        factory.openSession().use { session -> session.createQuery("from ${type.name}", type).resultList }
      }
      attempt("save ${type.simpleName}", failures) {
        factory.openSession().use { session ->
          linked.clear()
          inProgress.clear()
          val transaction = session.beginTransaction()
          try {
            val created = create(session, type)
            session.flush()
            val id = factory.persistenceUnitUtil.getIdentifier(created)
            val expected = values(created)
            session.clear()
            val found = checkNotNull(session.find(type, id)) { "the saved row was not found" }
            val actual = values(found)
            check(actual == expected) { "saved $expected, read $actual" }
          }
          finally {
            // An open transaction keeps a lock on the sequence in H2 and blocks the next entity.
            transaction.rollback()
          }
        }
      }
    }
  }

  private fun tablesOf(type: Class<*>): Set<String> {
    val metamodel = factory.unwrap(org.hibernate.engine.spi.SessionFactoryImplementor::class.java).mappingMetamodel as MappingMetamodelImplementor
    val persister = metamodel.getEntityDescriptor(type.name) as AbstractEntityPersister
    return persister.querySpaces.map { it.toString().uppercase(Locale.ROOT) }.toSet()
  }

  private fun create(session: Session, type: Class<*>): Any {
    val instance = type.getDeclaredConstructor().also { it.isAccessible = true }.newInstance()
    inProgress.add(type)
    fill(session, instance)
    inProgress.remove(type)
    session.persist(instance)
    return instance
  }

  /** Uses an existing row when the target table is out of scope: that table can lack pending columns. */
  private fun reference(session: Session, type: Class<*>): Any {
    val concrete = if (Modifier.isAbstract(type.modifiers)) {
      factory.metamodel.entities.map { it.javaType }.filter { type.isAssignableFrom(it) && !Modifier.isAbstract(it.modifiers) }.minBy { it.simpleName }
    }
    else type
    if (selected.containsAll(tablesOf(concrete))) return linked[concrete] ?: create(session, concrete).also { linked[concrete] = it }
    val table = type.getAnnotation(jakarta.persistence.Table::class.java).name
    val idField = fields(type).single { it.isAnnotationPresent(Id::class.java) }
    val column = idField.name
    val id = session.createNativeQuery("select min($column) from $table", idField.type.kotlin.javaObjectType).singleResult
    return session.getReference(type, id)
  }

  private fun fields(type: Class<*>): List<Field> =
    generateSequence<Class<*>>(type) { it.superclass }.takeWhile { it != Any::class.java }.toList().reversed()
      .flatMap { it.declaredFields.toList() }.filter { !Modifier.isStatic(it.modifiers) && !it.isSynthetic }
      .onEach { it.isAccessible = true }

  private fun fill(session: Session, target: Any) {
    val all = fields(target.javaClass)
    for (field in all) {
      when {
        field.isAnnotationPresent(GeneratedValue::class.java) || field.isAnnotationPresent(Version::class.java) -> continue
        field.isAnnotationPresent(OneToMany::class.java) -> continue
        field.isAnnotationPresent(ManyToOne::class.java) || field.isAnnotationPresent(OneToOne::class.java) -> {
          val join = field.getAnnotation(JoinColumn::class.java)
          // A nullable association can close a cycle, such as damage report -> technician -> ... -> damage report.
          if (field.type in inProgress && join?.nullable != false) continue
          val other = reference(session, field.type)
          field.set(target, other)
          if (join != null && !join.insertable) {
            all.single { it.isAnnotationPresent(Id::class.java) && it.getAnnotation(Column::class.java)?.name == join.name }
              .set(target, factory.persistenceUnitUtil.getIdentifier(other))
          }
        }
        field.isAnnotationPresent(ManyToMany::class.java) -> add(field, target, reference(session, elementType(field)))
        field.isAnnotationPresent(ElementCollection::class.java) -> {
          val element = elementType(field)
          repeat(2) {
            add(field, target, if (element.isAnnotationPresent(Embeddable::class.java)) {
              element.getDeclaredConstructor().newInstance().also { fill(session, it) }
            }
            else "tag${counter++}")
          }
        }
        field.isAnnotationPresent(Embedded::class.java) || field.isAnnotationPresent(EmbeddedId::class.java) -> fill(session, field.get(target))
        field.isAnnotationPresent(Id::class.java) && field.type == java.lang.Long::class.java -> continue
        else -> sample(field, field.get(target))?.let { field.set(target, it) }
      }
    }
  }

  private fun elementType(field: Field): Class<*> = (field.genericType as ParameterizedType).actualTypeArguments[0] as Class<*>

  @Suppress("UNCHECKED_CAST")
  private fun add(field: Field, target: Any, value: Any) {
    (field.get(target) as MutableCollection<Any>).add(value)
  }

  private fun sample(field: Field, current: Any?): Any? {
    val length = field.getAnnotation(Column::class.java)?.length ?: 255
    return when (val type = field.type.kotlin.javaObjectType) {
      String::class.java -> if (current is String && current.isNotBlank()) null else if (length <= 3) "Z${counter++ % 10}" else ("v${counter++}").padEnd(length, 'x')
      Int::class.javaObjectType -> counter++
      Long::class.javaObjectType -> null
      Boolean::class.javaObjectType -> true
      BigDecimal::class.java -> BigDecimal("12.34")
      Instant::class.java -> Instant.parse("2026-05-04T03:02:01Z")
      LocalDate::class.java -> LocalDate.parse("2026-05-04")
      else -> if (type.isEnum) type.enumConstants[1] else error("No sample for $field")
    }
  }

  private fun values(target: Any): Map<String, String> = buildMap {
    for (field in fields(Hibernate.getClass(target))) {
      val value = field.get(target)
      when {
        field.isAnnotationPresent(OneToMany::class.java) -> continue
        field.isAnnotationPresent(ManyToOne::class.java) || field.isAnnotationPresent(OneToOne::class.java) ->
          put(field.name, value?.let { factory.persistenceUnitUtil.getIdentifier(it).toString() }.toString())
        field.isAnnotationPresent(ManyToMany::class.java) ->
          put(field.name, (value as Collection<*>).map { factory.persistenceUnitUtil.getIdentifier(it).toString() }.sorted().toString())
        field.isAnnotationPresent(ElementCollection::class.java) ->
          put(field.name, (value as Collection<*>).map { if (it is String) it else values(it!!).toString() }.let { if (value is List<*>) it else it.sorted() }.toString())
        field.isAnnotationPresent(Embedded::class.java) || field.isAnnotationPresent(EmbeddedId::class.java) -> put(field.name, values(value!!).toString())
        value is BigDecimal -> put(field.name, value.stripTrailingZeros().toPlainString())
        else -> put(field.name, value.toString())
      }
    }
  }
}

@Suppress("LongMethod")
private fun verifyService(name: String) {
  val operations = Operations()
  fun time(value: String): OffsetDateTime = OffsetDateTime.parse(value)
  val failures = mutableListOf<String>()
  attempt(name, failures) {
    when (name) {
      "quote-rounding" -> {
        check(operations.quote(BigDecimal("0.335"), 3, 2).compareTo(BigDecimal("2.01")) == 0)
        check(operations.quote(BigDecimal("1.005"), 1, 1).compareTo(BigDecimal("1.01")) == 0)
        check(operations.quote(BigDecimal.ZERO, 3, 2).signum() == 0)
        check(runCatching { operations.quote(BigDecimal.ONE, 0, 1) }.isFailure)
      }
      "csv-fields" -> {
        check(operations.csv(listOf("a,b", "say \"hi\"", "line\nbreak", "", "Grüße")) == "\"a,b\",\"say \"\"hi\"\"\",\"line\nbreak\",,Grüße\r\n")
        check(operations.csv(listOf("a\rb", "plain")) == "\"a\rb\",plain\r\n")
        check(operations.csv(listOf("", "")) == ",\r\n")
      }
      "depot-input" -> {
        Locale.setDefault(Locale.forLanguageTag("tr-TR"))
        check(operations.canonicalCode(" \tber-01\n") == "BER-01")
        check(operations.canonicalCode("izmir-01") == "IZMIR-01")
      }
      "return-offsets" -> {
        val due = time("2026-10-25T02:30:00+02:00")
        check(operations.lateHours(due, time("2026-10-25T01:45:00Z")) == 1L)
        check(operations.lateHours(due, time("2026-10-25T00:45:00Z")) == 0L)
        check(operations.lateHours(due, time("2026-10-25T00:45:01Z")) == 1L)
        check(operations.lateHours(due, time("2026-10-25T01:45:01Z")) == 2L)
        check(operations.lateHours(due, time("2026-10-25T01:00:00+02:00")) == 0L)
      }
      else -> error("Unknown check $name")
    }
  }
  println("RESULT " + ObjectMapper().writeValueAsString(mapOf("case" to name, "passed" to failures.isEmpty(), "failures" to failures)))
}
