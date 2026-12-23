package com.meridian.hire.model.billing

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "payment_allocation")
class PaymentAllocation : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "price_entry_id", nullable = false)
  lateinit var priceEntry: PriceEntry

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tenant_id")
  var tenant: Tenant? = null

  @Column(name = "reference", nullable = false, length = 40)
  var reference: String = ""

  @Column(name = "remarks", nullable = false, length = 200)
  var remarks: String = ""

  @Column(name = "active")
  var active: Boolean? = null

  @Column(name = "rate_percent", precision = 5, scale = 2)
  var ratePercent: BigDecimal? = null

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH
}
