package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.PrimaryKeyJoinColumn
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "machine")
@PrimaryKeyJoinColumn(name = "asset_id")
class Machine : Asset() {
  @Column(name = "service_interval_days", nullable = false)
  var serviceIntervalDays: Int = 90

  @Column(name = "power_kw", precision = 10, scale = 2)
  var powerKw: BigDecimal? = null
}
