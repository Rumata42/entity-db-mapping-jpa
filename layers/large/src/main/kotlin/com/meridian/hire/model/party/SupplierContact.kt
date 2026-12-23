package com.meridian.hire.model.party

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.Instant
import java.time.LocalDate

@Entity
@Table(name = "supplier_contact")
class SupplierContact : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "region_id")
  var region: Region? = null

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "customer_id")
  var customer: Customer? = null

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH

  @Column(name = "priority")
  var priority: Int? = null

  @Column(name = "quantity")
  var quantity: Int? = null

  @Column(name = "reference", length = 40)
  var reference: String? = null

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH
}
