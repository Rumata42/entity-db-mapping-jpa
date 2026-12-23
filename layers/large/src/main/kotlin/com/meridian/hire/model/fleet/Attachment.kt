package com.meridian.hire.model.fleet

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "attachment")
class Attachment : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "asset_model_id", nullable = false)
  lateinit var assetModel: AssetModel

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "asset_meter_id")
  var assetMeter: AssetMeter? = null

  @Column(name = "remarks", length = 200)
  var remarks: String? = null

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "priority")
  var priority: Int? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false
}
