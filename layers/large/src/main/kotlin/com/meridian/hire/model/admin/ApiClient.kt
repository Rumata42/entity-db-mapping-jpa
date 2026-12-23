package com.meridian.hire.model.admin

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.party.Tenant
import com.meridian.hire.model.transport.Shipment
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "api_client")
class ApiClient : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "shipment_id", nullable = false)
  lateinit var shipment: Shipment

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "reference", length = 40)
  var reference: String? = null

  @Column(name = "approved_by", length = 80)
  var approvedBy: String? = null

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""

  @Column(name = "total_amount", precision = 14, scale = 2)
  var totalAmount: BigDecimal? = null
}
