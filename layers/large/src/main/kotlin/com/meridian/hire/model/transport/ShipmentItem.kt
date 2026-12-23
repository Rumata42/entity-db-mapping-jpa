package com.meridian.hire.model.transport

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.party.Tenant
import com.meridian.hire.model.service.WarrantyClaim
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

@Entity
@Table(name = "shipment_item")
class ShipmentItem : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "warranty_claim_id", nullable = false)
  lateinit var warrantyClaim: WarrantyClaim

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "route_id", nullable = false)
  lateinit var route: Route

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tenant_id")
  var tenant: Tenant? = null

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH

  @Column(name = "weight_kg", precision = 10, scale = 3)
  var weightKg: BigDecimal? = null
}
