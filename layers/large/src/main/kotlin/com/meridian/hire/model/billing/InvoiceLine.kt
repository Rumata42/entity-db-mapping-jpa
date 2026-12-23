package com.meridian.hire.model.billing

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.hire.DamageReport
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "invoice_line")
class InvoiceLine : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "price_list_id", nullable = false)
  lateinit var priceList: PriceList

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "damage_report_id", nullable = false)
  lateinit var damageReport: DamageReport

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "active")
  var active: Boolean? = null

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "sequence_number", nullable = false)
  var sequenceNumber: Int = 0

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""
}
