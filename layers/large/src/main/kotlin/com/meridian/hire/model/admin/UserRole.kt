package com.meridian.hire.model.admin

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.transport.Shipment
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "user_role")
class UserRole : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "shipment_id", nullable = false)
  lateinit var shipment: Shipment

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "rate_percent", precision = 5, scale = 2)
  var ratePercent: BigDecimal? = null

  @Column(name = "sequence_number")
  var sequenceNumber: Int? = null

  @Column(name = "priority")
  var priority: Int? = null

  @Column(name = "active")
  var active: Boolean? = null

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "quantity")
  var quantity: Int? = null
}
