package com.meridian.hire.model.party

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "supplier")
class Supplier : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "city_id")
  var city: City? = null

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "customer_address_id", nullable = false)
  lateinit var customerAddress: CustomerAddress

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tenant_id")
  var tenant: Tenant? = null

  @Column(name = "sequence_number")
  var sequenceNumber: Int? = null

  @Column(name = "approved_by", nullable = false, length = 140)
  var approvedBy: String = ""

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "weight_kg", precision = 10, scale = 3)
  var weightKg: BigDecimal? = null
}
