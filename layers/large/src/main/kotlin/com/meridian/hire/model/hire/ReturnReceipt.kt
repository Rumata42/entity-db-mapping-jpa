package com.meridian.hire.model.hire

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
@Table(name = "return_receipt")
class ReturnReceipt : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "hire_line_id", nullable = false)
  lateinit var hireLine: HireLine

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "hire_extension_id")
  var hireExtension: HireExtension? = null

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""

  @Column(name = "remarks", length = 200)
  var remarks: String? = null

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "quantity")
  var quantity: Int? = null

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "total_amount", precision = 14, scale = 2)
  var totalAmount: BigDecimal? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "approved_by", nullable = false, length = 80)
  var approvedBy: String = ""
}
