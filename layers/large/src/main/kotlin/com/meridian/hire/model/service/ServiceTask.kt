package com.meridian.hire.model.service

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.billing.Payment
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "service_task")
class ServiceTask : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "payment_id")
  var payment: Payment? = null

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "technician_id", nullable = false)
  lateinit var technician: Technician

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "reference", nullable = false, length = 40)
  var reference: String = ""

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""

  @Column(name = "total_amount", nullable = false, precision = 14, scale = 2)
  var totalAmount: BigDecimal = BigDecimal.ZERO
}
