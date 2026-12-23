package com.meridian.hire.model.billing

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.hire.HireExtension
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "discount")
class Discount : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "hire_extension_id", nullable = false)
  lateinit var hireExtension: HireExtension

  @Column(name = "rate_percent", precision = 5, scale = 2)
  var ratePercent: BigDecimal? = null

  @Column(name = "reference", length = 40)
  var reference: String? = null

  @Column(name = "recorded_at")
  var recordedAt: Instant? = null

  @Column(name = "status", length = 20)
  var status: String? = null

  @Column(name = "weight_kg", nullable = false, precision = 10, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO

  @Column(name = "description", length = 500)
  var description: String? = null

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "remarks", length = 200)
  var remarks: String? = null
}
