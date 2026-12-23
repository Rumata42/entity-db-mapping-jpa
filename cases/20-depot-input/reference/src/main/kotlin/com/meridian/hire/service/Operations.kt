package com.meridian.hire.service

import org.springframework.stereotype.Service
import java.math.BigDecimal
import java.math.RoundingMode
import java.time.Duration
import java.time.OffsetDateTime
import java.util.Locale

@Service
class Operations {
  fun quote(rate: BigDecimal, days: Int, units: Int): BigDecimal {
    require(rate.signum() >= 0 && days > 0 && units > 0)
    return rate.multiply(BigDecimal(days)).multiply(BigDecimal(units)).setScale(2, RoundingMode.HALF_UP)
  }

  fun overlaps(start: OffsetDateTime, end: OffsetDateTime, otherStart: OffsetDateTime, otherEnd: OffsetDateTime): Boolean {
    require(start.isBefore(end) && otherStart.isBefore(otherEnd))
    return start.isBefore(otherEnd) && end.isAfter(otherStart)
  }

  fun csv(values: List<String>): String = values.joinToString(",") {
    if (it.any { char -> char in ",\"\r\n" }) "\"${it.replace("\"", "\"\"")}\"" else it
  } + "\r\n"

  fun canonicalCode(value: String): String = value.trim().uppercase(Locale.ROOT)

  fun lateHours(dueAt: OffsetDateTime, returnedAt: OffsetDateTime): Long {
    val elapsed = Duration.between(dueAt.toInstant(), returnedAt.toInstant()).minusMinutes(15)
    if (elapsed.isNegative || elapsed.isZero) return 0
    val hours = elapsed.toHours()
    return hours + if (elapsed == Duration.ofHours(hours)) 0 else 1
  }
}
