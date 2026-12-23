package com.meridian.hire.model.fleet

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.party.CustomerNote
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
@Table(name = "asset")
class Asset : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "customer_note_id", nullable = false)
  lateinit var customerNote: CustomerNote

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "status", length = 20)
  var status: String? = null

  @Column(name = "sequence_number")
  var sequenceNumber: Int? = null

  @Column(name = "weight_kg", nullable = false, precision = 10, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "starts_on")
  var startsOn: LocalDate? = null

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH
}
