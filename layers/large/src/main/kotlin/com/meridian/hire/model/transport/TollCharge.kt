package com.meridian.hire.model.transport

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
@Table(name = "toll_charge")
class TollCharge : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "shipment_id", nullable = false)
  lateinit var shipment: Shipment

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "route_id", nullable = false)
  lateinit var route: Route

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "description", length = 500)
  var description: String? = null

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "quantity")
  var quantity: Int? = null

  @Column(name = "reference", length = 40)
  var reference: String? = null

  @Column(name = "sequence_number")
  var sequenceNumber: Int? = null

  @Column(name = "weight_kg", precision = 10, scale = 3)
  var weightKg: BigDecimal? = null
}
