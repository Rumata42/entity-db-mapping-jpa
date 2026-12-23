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
    return rate.setScale(2, RoundingMode.HALF_UP).multiply(BigDecimal(days)).multiply(BigDecimal(units))
  }

  fun overlaps(start: OffsetDateTime, end: OffsetDateTime, otherStart: OffsetDateTime, otherEnd: OffsetDateTime): Boolean {
    require(start.isBefore(end) && otherStart.isBefore(otherEnd))
    return !start.isAfter(otherEnd) && !end.isBefore(otherStart)
  }

  fun csv(values: List<String>): String = values.joinToString(",") {
    if (it.contains(',')) "\"$it\"" else it
  } + "\r\n"

  fun canonicalCode(value: String): String = value.uppercase(Locale.ROOT)

  fun lateHours(dueAt: OffsetDateTime, returnedAt: OffsetDateTime): Long {
    val minutes = Duration.between(dueAt.toLocalDateTime(), returnedAt.toLocalDateTime()).toMinutes()
    return if (minutes <= 15) 0 else (minutes - 15 + 59) / 60
  }
}
