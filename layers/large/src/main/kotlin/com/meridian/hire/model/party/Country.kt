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
@Table(name = "country")
class Country : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "sequence_number", nullable = false)
  var sequenceNumber: Int = 0

  @Column(name = "rate_percent", nullable = false, precision = 5, scale = 2)
  var ratePercent: BigDecimal = BigDecimal.ZERO

  @Column(name = "weight_kg", nullable = false, precision = 10, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO

  @Column(name = "total_amount", precision = 14, scale = 2)
  var totalAmount: BigDecimal? = null

  @Column(name = "reference", length = 40)
  var reference: String? = null
}
