package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import java.math.BigDecimal

@Embeddable
class CoverageTier {
  @Column(name = "max_days", nullable = false)
  var maxDays: Int = 30

  @Column(name = "coverage_percent", nullable = false, precision = 5, scale = 2)
  var coveragePercent: BigDecimal = BigDecimal("100.00")
}
