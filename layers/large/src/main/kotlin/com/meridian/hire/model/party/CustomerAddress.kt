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
@Table(name = "customer_address")
class CustomerAddress : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "region_id")
  var region: Region? = null

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tenant_id")
  var tenant: Tenant? = null

  @Column(name = "weight_kg", nullable = false, precision = 10, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO

  @Column(name = "rate_percent", nullable = false, precision = 5, scale = 2)
  var ratePercent: BigDecimal = BigDecimal.ZERO

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""

  @Column(name = "active")
  var active: Boolean? = null

  @Column(name = "sequence_number", nullable = false)
  var sequenceNumber: Int = 0

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "description", length = 500)
  var description: String? = null

  @Column(name = "delivery_hint", length = 160)
  var deliveryHint: String? = null
}
