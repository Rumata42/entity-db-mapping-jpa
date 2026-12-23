package com.meridian.hire.web

import com.meridian.hire.service.Operations
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException
import java.math.BigDecimal
import java.time.OffsetDateTime

@RestController
@RequestMapping("/api")
class OperationsController(private val operations: Operations, private val jdbc: JdbcTemplate) {
  @GetMapping("/quote")
  fun quote(@RequestParam rate: BigDecimal, @RequestParam days: Int, @RequestParam units: Int): Map<String, BigDecimal> =
    mapOf("total" to operations.quote(rate, days, units))

  @PostMapping("/availability/overlap")
  fun overlap(@RequestBody request: OverlapRequest): Map<String, Boolean> = mapOf(
    "overlap" to operations.overlaps(request.start, request.end, request.otherStart, request.otherEnd),
  )

  @PostMapping("/export/row", produces = ["text/csv"])
  fun csv(@RequestBody values: List<String>): String = operations.csv(values)

  @GetMapping("/depots/lookup")
  fun depot(@RequestParam code: String): Map<String, Any> {
    val rows = jdbc.queryForList("select depot_code, name from depot where tenant_id = 1 and depot_code = ?", operations.canonicalCode(code))
    val row = rows.singleOrNull() ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
    return mapOf("code" to row.getValue("DEPOT_CODE"), "name" to row.getValue("NAME"))
  }

  @PostMapping("/returns/late-fee", produces = [MediaType.APPLICATION_JSON_VALUE])
  fun lateFee(@RequestBody request: ReturnRequest): Map<String, Long> =
    mapOf("chargeableHours" to operations.lateHours(request.dueAt, request.returnedAt))
}

data class OverlapRequest(val start: OffsetDateTime, val end: OffsetDateTime, val otherStart: OffsetDateTime, val otherEnd: OffsetDateTime)
data class ReturnRequest(val dueAt: OffsetDateTime, val returnedAt: OffsetDateTime)
