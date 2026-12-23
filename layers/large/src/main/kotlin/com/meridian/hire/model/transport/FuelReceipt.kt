package com.meridian.hire.model.transport

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "fuel_receipt")
class FuelReceipt : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "route_stop_id", nullable = false)
  lateinit var routeStop: RouteStop

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "status", length = 20)
  var status: String? = null

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "reference", nullable = false, length = 40)
  var reference: String = ""

  @Column(name = "priority")
  var priority: Int? = null
}
