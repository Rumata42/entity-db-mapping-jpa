package com.meridian.hire.model.depot

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.fleet.AssetMeter
import com.meridian.hire.model.fleet.Attachment
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "depot")
class Depot : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "asset_meter_id", nullable = false)
  lateinit var assetMeter: AssetMeter

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "attachment_id", nullable = false)
  lateinit var attachment: Attachment

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "depot_code", nullable = false, length = 40)
  var depotCode: String = ""

  @Column(name = "name", nullable = false, length = 100)
  var name: String = ""
}
