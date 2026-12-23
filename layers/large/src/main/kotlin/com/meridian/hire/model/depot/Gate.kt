package com.meridian.hire.model.depot

import com.meridian.hire.model.RecordBase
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
@Table(name = "gate")
class Gate : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "count_line_id", nullable = false)
  lateinit var countLine: CountLine

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "stock_movement_id", nullable = false)
  lateinit var stockMovement: StockMovement

  @Column(name = "approved_by", nullable = false, length = 80)
  var approvedBy: String = ""

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""

  @Column(name = "sequence_number", nullable = false)
  var sequenceNumber: Int = 0

  @Column(name = "starts_on")
  var startsOn: LocalDate? = null

  @Column(name = "rate_percent", precision = 5, scale = 2)
  var ratePercent: BigDecimal? = null

  @Column(name = "remarks", length = 200)
  var remarks: String? = null

  @Column(name = "total_amount", nullable = false, precision = 14, scale = 2)
  var totalAmount: BigDecimal = BigDecimal.ZERO

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH

  @Column(name = "clearance_meters", precision = 6, scale = 2)
  var clearanceMeters: BigDecimal? = null
}
