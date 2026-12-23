package com.meridian.hire.model.fleet

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "asset_photo")
class AssetPhoto : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "asset_model_id", nullable = false)
  lateinit var assetModel: AssetModel

  @Column(name = "rate_percent", nullable = false, precision = 5, scale = 2)
  var ratePercent: BigDecimal = BigDecimal.ZERO

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""

  @Column(name = "description", length = 500)
  var description: String? = null

  @Column(name = "sequence_number", nullable = false)
  var sequenceNumber: Int = 0

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "reference", length = 40)
  var reference: String? = null

  @Column(name = "starts_on")
  var startsOn: LocalDate? = null
}
