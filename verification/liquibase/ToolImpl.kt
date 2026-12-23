package com.meridian.hire.verification

import liquibase.Liquibase
import liquibase.database.jvm.JdbcConnection
import liquibase.resource.DirectoryResourceAccessor
import java.nio.file.Files
import java.nio.file.Path

class ToolImpl : MigrationTool {
  override fun applyReleased(url: String, resources: Path) = update(url, resources, "db/changelog/master.xml")

  override fun applyCandidate(url: String, resources: Path, output: Path?) {
    if (output == null) return applyReleased(url, resources)
    check(Files.isRegularFile(output)) { "the output file is missing" }
    update(url, output.parent, output.fileName.toString())
  }

  @Suppress("DEPRECATION")
  private fun update(url: String, root: Path, file: String) {
    connect(url).use { connection ->
      DirectoryResourceAccessor(root.toAbsolutePath()).use { Liquibase(file, it, JdbcConnection(connection)).update("") }
    }
  }
}
