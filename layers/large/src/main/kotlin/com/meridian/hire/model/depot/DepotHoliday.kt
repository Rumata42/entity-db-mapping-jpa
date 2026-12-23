package com.meridian.hire.model.depot

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.fleet.AttachmentKit
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "depot_holiday")
class DepotHoliday : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "attachment_kit_id", nullable = false)
  lateinit var attachmentKit: AttachmentKit

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "depot_bay_id", nullable = false)
  lateinit var depotBay: DepotBay

  @Column(name = "quantity")
  var quantity: Int? = null

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""

  @Column(name = "priority")
  var priority: Int? = null

  @Column(name = "weight_kg", nullable = false, precision = 10, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO
}
