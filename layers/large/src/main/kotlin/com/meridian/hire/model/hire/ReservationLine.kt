package com.meridian.hire.model.hire

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.depot.StockCount
import com.meridian.hire.model.depot.StockItem
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "reservation_line")
class ReservationLine : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "stock_count_id")
  var stockCount: StockCount? = null

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "stock_item_id", nullable = false)
  lateinit var stockItem: StockItem

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""

  @Column(name = "reference", length = 40)
  var reference: String? = null

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "weight_kg", nullable = false, precision = 10, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO
}
