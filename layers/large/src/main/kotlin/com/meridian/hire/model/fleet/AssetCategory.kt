package com.meridian.hire.model.fleet

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.party.CustomerContact
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "asset_category")
class AssetCategory : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "customer_contact_id", nullable = false)
  lateinit var customerContact: CustomerContact

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "total_amount", nullable = false, precision = 14, scale = 2)
  var totalAmount: BigDecimal = BigDecimal.ZERO

  @Column(name = "description", length = 500)
  var description: String? = null

  @Column(name = "rate_percent", precision = 5, scale = 2)
  var ratePercent: BigDecimal? = null

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "priority")
  var priority: Int? = null
}
