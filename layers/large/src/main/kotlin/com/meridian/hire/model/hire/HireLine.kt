package com.meridian.hire.model.hire

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.depot.StockCount
import com.meridian.hire.model.depot.StockMovement
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "hire_line")
class HireLine : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "stock_count_id", nullable = false)
  lateinit var stockCount: StockCount

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "stock_movement_id", nullable = false)
  lateinit var stockMovement: StockMovement

  @Column(name = "sequence_number", nullable = false)
  var sequenceNumber: Int = 0

  @Column(name = "description", length = 500)
  var description: String? = null

  @Column(name = "approved_by", nullable = false, length = 80)
  var approvedBy: String = ""

  @Column(name = "rate_percent", nullable = false, precision = 5, scale = 2)
  var ratePercent: BigDecimal = BigDecimal.ZERO

  @Column(name = "active")
  var active: Boolean? = null

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "priority")
  var priority: Int? = null

  @Column(name = "recorded_at")
  var recordedAt: Instant? = null
}
