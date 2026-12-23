package com.meridian.hire.model.transport

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "trailer")
class Trailer : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "carrier_id", nullable = false)
  lateinit var carrier: Carrier

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "sequence_number", nullable = false)
  var sequenceNumber: Int = 0

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "rate_percent", nullable = false, precision = 5, scale = 2)
  var ratePercent: BigDecimal = BigDecimal.ZERO

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "weight_kg", nullable = false, precision = 10, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO
}
