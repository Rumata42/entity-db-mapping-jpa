package com.meridian.hire.model.hire

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.depot.StockMovement
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "reservation")
class Reservation : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "stock_movement_id")
  var stockMovement: StockMovement? = null

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""

  @Column(name = "weight_kg", precision = 10, scale = 3)
  var weightKg: BigDecimal? = null
}
