package com.meridian.hire.model.hire

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.depot.Gate
import com.meridian.hire.model.depot.StockMovement
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "order_note")
class OrderNote : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "gate_id", nullable = false)
  lateinit var gate: Gate

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "stock_movement_id", nullable = false)
  lateinit var stockMovement: StockMovement

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""

  @Column(name = "sequence_number")
  var sequenceNumber: Int? = null

  @Column(name = "quantity")
  var quantity: Int? = null

  @Column(name = "rate_percent", nullable = false, precision = 5, scale = 2)
  var ratePercent: BigDecimal = BigDecimal.ZERO
}
