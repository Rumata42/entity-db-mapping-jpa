package com.meridian.hire.model.transport

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "shipment")
class Shipment : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "truck_id", nullable = false)
  lateinit var truck: Truck

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "carrier_id", nullable = false)
  lateinit var carrier: Carrier

  @Column(name = "description", length = 500)
  var description: String? = null

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "remarks", nullable = false, length = 200)
  var remarks: String = ""

  @Column(name = "starts_on")
  var startsOn: LocalDate? = null

  @Column(name = "seal_number", length = 30)
  var sealNumber: String? = null
}
