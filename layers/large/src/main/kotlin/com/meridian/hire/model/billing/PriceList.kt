package com.meridian.hire.model.billing

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.hire.HandoverPhoto
import com.meridian.hire.model.hire.HireExtension
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "price_list")
class PriceList : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "handover_photo_id", nullable = false)
  lateinit var handoverPhoto: HandoverPhoto

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "hire_extension_id", nullable = false)
  lateinit var hireExtension: HireExtension

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "sequence_number")
  var sequenceNumber: Int? = null

  @Column(name = "reference", length = 40)
  var reference: String? = null

  @Column(name = "priority")
  var priority: Int? = null

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "remarks", nullable = false, length = 200)
  var remarks: String = ""

  @Column(name = "total_amount", nullable = false, precision = 14, scale = 2)
  var totalAmount: BigDecimal = BigDecimal.ZERO
}
