package com.meridian.hire.model.transport

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.party.Tenant
import com.meridian.hire.model.service.SparePart
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "route_stop")
class RouteStop : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "spare_part_id", nullable = false)
  lateinit var sparePart: SparePart

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "remarks", length = 200)
  var remarks: String? = null

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "status", length = 20)
  var status: String? = null

  @Column(name = "total_amount", nullable = false, precision = 14, scale = 2)
  var totalAmount: BigDecimal = BigDecimal.ZERO

  @Column(name = "priority")
  var priority: Int? = null

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0
}
