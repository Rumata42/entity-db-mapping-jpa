package com.meridian.hire.model.fleet

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "inspection")
class Inspection : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "attachment_id", nullable = false)
  lateinit var attachment: Attachment

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "asset_model_id", nullable = false)
  lateinit var assetModel: AssetModel

  @Column(name = "weight_kg", nullable = false, precision = 10, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO

  @Column(name = "priority")
  var priority: Int? = null

  @Column(name = "description", length = 500)
  var description: String? = null

  @Column(name = "reference", nullable = false, length = 40)
  var reference: String = ""

  @Column(name = "quantity")
  var quantity: Int? = null

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""
}
