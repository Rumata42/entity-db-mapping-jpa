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

@Entity
@Table(name = "stock_count")
class StockCount : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "depot_shift_id", nullable = false)
  lateinit var depotShift: DepotShift

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "depot_bay_id")
  var depotBay: DepotBay? = null

  @Column(name = "remarks", length = 200)
  var remarks: String? = null

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""

  @Column(name = "priority")
  var priority: Int? = null

  @Column(name = "total_amount", precision = 14, scale = 2)
  var totalAmount: BigDecimal? = null

  @Column(name = "reference", nullable = false, length = 40)
  var reference: String = ""

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""
}
