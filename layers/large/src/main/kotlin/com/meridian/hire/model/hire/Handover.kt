package com.meridian.hire.model.hire

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.depot.Gate
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "handover")
class Handover : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "hire_line_id", nullable = false)
  lateinit var hireLine: HireLine

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "gate_id", nullable = false)
  lateinit var gate: Gate

  @Column(name = "remarks", nullable = false, length = 200)
  var remarks: String = ""

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "status", length = 20)
  var status: String? = null

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "rate_percent", nullable = false, precision = 5, scale = 2)
  var ratePercent: BigDecimal = BigDecimal.ZERO

  @Column(name = "active")
  var active: Boolean? = null

  @Column(name = "quantity")
  var quantity: Int? = null
}
