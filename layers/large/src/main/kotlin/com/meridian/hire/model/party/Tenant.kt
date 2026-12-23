package com.meridian.hire.model.party

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "tenant")
class Tenant : RecordBase() {
  @Column(name = "weight_kg", precision = 10, scale = 3)
  var weightKg: BigDecimal? = null

  @Column(name = "status", length = 20)
  var status: String? = null

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "reference", length = 40)
  var reference: String? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false
}
