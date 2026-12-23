package com.meridian.hire.model.billing

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "invoice")
class Invoice : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "price_list_id", nullable = false)
  lateinit var priceList: PriceList

  @Column(name = "weight_kg", nullable = false, precision = 14, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO

  @Column(name = "remarks", nullable = false, length = 200)
  var remarks: String = ""

  @Column(name = "approved_by", nullable = false, length = 80)
  var approvedBy: String = ""

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "total_amount", nullable = false, precision = 14, scale = 2)
  var totalAmount: BigDecimal = BigDecimal.ZERO
}
