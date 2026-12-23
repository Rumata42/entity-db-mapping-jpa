package com.meridian.hire.model.party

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
@Table(name = "customer")
class Customer : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "city_id", nullable = false)
  lateinit var city: City

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "country_id", nullable = false)
  lateinit var country: Country

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "active")
  var active: Boolean? = null

  @Column(name = "rate_percent", nullable = false, precision = 5, scale = 2)
  var ratePercent: BigDecimal = BigDecimal.ZERO

  @Column(name = "weight_kg", nullable = false, precision = 10, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "starts_on")
  var startsOn: LocalDate? = null

  @Column(name = "status", length = 20)
  var status: String? = null
}
