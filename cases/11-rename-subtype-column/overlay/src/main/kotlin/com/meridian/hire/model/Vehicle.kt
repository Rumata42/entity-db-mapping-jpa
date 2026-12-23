package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.PrimaryKeyJoinColumn
import jakarta.persistence.Table

@Entity
@Table(name = "vehicle")
@PrimaryKeyJoinColumn(name = "asset_id")
class Vehicle : Asset() {
  @Column(length = 17, nullable = false, unique = true)
  var vin: String = ""

  @Column(name = "passenger_capacity", nullable = false)
  var passengerCapacity: Int = 2
}
