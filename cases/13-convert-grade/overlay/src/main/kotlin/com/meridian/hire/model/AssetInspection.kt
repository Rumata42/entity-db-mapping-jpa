package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.IdClass
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table


@Entity
@Table(name = "asset_inspection")
@IdClass(InspectionId::class)
class AssetInspection {
  @Id
  @Column(name = "asset_id")
  var assetId: Long = 0

  @Id
  @Column(name = "inspection_number")
  var inspectionNumber: Int = 0

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "asset_id", insertable = false, updatable = false)
  var asset: Asset? = null

  @Column(nullable = false)
  var passed: Boolean = false

  @Column(nullable = false)
  var grade: Int = 1
}
