package com.meridian.hire.model.transport

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.service.PartUsage
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "route")
class Route : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "part_usage_id", nullable = false)
  lateinit var partUsage: PartUsage

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "trailer_id")
  var trailer: Trailer? = null

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "reference", nullable = false, length = 40)
  var reference: String = ""

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "weight_kg", nullable = false, precision = 10, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO
}
