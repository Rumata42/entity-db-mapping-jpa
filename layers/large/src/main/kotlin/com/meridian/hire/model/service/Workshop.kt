package com.meridian.hire.model.service

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.billing.Discount
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

@Entity
@Table(name = "workshop")
class Workshop : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "discount_id", nullable = false)
  lateinit var discount: Discount

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "starts_on")
  var startsOn: LocalDate? = null

  @Column(name = "recorded_at")
  var recordedAt: Instant? = null

  @Column(name = "weight_kg", precision = 10, scale = 3)
  var weightKg: BigDecimal? = null

  @Column(name = "sequence_number")
  var sequenceNumber: Int? = null

  @Column(name = "remarks", length = 200)
  var remarks: String? = null

  @Column(name = "reference", nullable = false, length = 40)
  var reference: String = ""

  @Column(name = "rate_percent", precision = 5, scale = 2)
  var ratePercent: BigDecimal? = null
}
