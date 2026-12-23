package com.meridian.hire.model.depot

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "stock_item")
class StockItem : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "depot_id", nullable = false)
  lateinit var depot: Depot

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "depot_holiday_id", nullable = false)
  lateinit var depotHoliday: DepotHoliday

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "approved_by", length = 80)
  var approvedBy: String? = null

  @Column(name = "remarks", length = 200)
  var remarks: String? = null

  @Column(name = "total_amount", precision = 14, scale = 2)
  var totalAmount: BigDecimal? = null

  @Column(name = "reference", length = 40)
  var reference: String? = null

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""
}
