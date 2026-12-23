package com.meridian.hire.model.fleet

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.Instant
import java.time.LocalDate

@Entity
@Table(name = "asset_meter")
class AssetMeter : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "asset_category_id", nullable = false)
  lateinit var assetCategory: AssetCategory

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tenant_id")
  var tenant: Tenant? = null

  @Column(name = "sequence_number")
  var sequenceNumber: Int? = null

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH

  @Column(name = "quantity")
  var quantity: Int? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "calibrated_on")
  var calibratedOn: LocalDate? = null
}
