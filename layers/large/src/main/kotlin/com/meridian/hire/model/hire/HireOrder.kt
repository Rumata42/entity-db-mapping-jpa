package com.meridian.hire.model.hire

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.depot.StockCount
import com.meridian.hire.model.depot.StockItem
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "hire_order")
class HireOrder : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "stock_count_id", nullable = false)
  lateinit var stockCount: StockCount

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "stock_item_id")
  var stockItem: StockItem? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "status", length = 20)
  var status: String? = null

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""

  @Column(name = "rate_percent", nullable = false, precision = 5, scale = 2)
  var ratePercent: BigDecimal = BigDecimal.ZERO

  @Column(name = "remarks", nullable = false, length = 200)
  var remarks: String = ""

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH

  @Column(name = "total_amount", nullable = false, precision = 14, scale = 2)
  var totalAmount: BigDecimal = BigDecimal.ZERO

  @Column(name = "sequence_number", nullable = false)
  var sequenceNumber: Int = 0
}
