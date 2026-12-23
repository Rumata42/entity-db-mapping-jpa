package com.meridian.hire.model.service

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "warranty_claim")
class WarrantyClaim : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "service_plan_id", nullable = false)
  lateinit var servicePlan: ServicePlan

  @Column(name = "reference", nullable = false, length = 40)
  var reference: String = ""

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "description", length = 500)
  var description: String? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "priority")
  var priority: Int? = null
}
