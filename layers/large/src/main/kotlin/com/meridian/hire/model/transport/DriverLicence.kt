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
@Table(name = "driver_licence")
class DriverLicence : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "driver_id", nullable = false)
  lateinit var driver: Driver

  @Column(name = "licence_class", nullable = false, length = 10)
  var licenceClass: String = ""

  @Column(name = "valid_until", nullable = false)
  var validUntil: LocalDate = LocalDate.EPOCH
}
