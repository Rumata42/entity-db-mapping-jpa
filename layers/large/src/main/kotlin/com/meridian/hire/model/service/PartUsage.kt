package com.meridian.hire.model.service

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
@Table(name = "part_usage")
class PartUsage : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "technician_id", nullable = false)
  lateinit var technician: Technician

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "weight_kg", precision = 10, scale = 3)
  var weightKg: BigDecimal? = null

  @Column(name = "sequence_number")
  var sequenceNumber: Int? = null

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "remarks", nullable = false, length = 200)
  var remarks: String = ""
}
