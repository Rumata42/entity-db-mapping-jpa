package com.meridian.hire.model.transport

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "truck")
class Truck : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "driver_id")
  var driver: Driver? = null

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "carrier_id", nullable = false)
  lateinit var carrier: Carrier

  @Column(name = "recorded_at")
  var recordedAt: Instant? = null

  @Column(name = "total_amount", precision = 14, scale = 2)
  var totalAmount: BigDecimal? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""

  @Column(name = "reference", nullable = false, length = 40)
  var reference: String = ""

  @Column(name = "approved_by", length = 80)
  var approvedBy: String? = null

  @Column(name = "title", length = 120)
  var title: String? = null
}
