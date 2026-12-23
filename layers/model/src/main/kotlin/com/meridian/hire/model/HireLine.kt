package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Embedded
import jakarta.persistence.EmbeddedId
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.MapsId
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "hire_line")
class HireLine {
  @EmbeddedId
  var id: HireLineId = HireLineId()

  @MapsId("orderId")
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "order_id", nullable = false)
  lateinit var order: HireOrder

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "asset_id", nullable = false)
  lateinit var asset: Asset

  @Column(nullable = false)
  var quantity: Int = 1

  @Embedded
  var dailyPrice: Money = Money()

  @Column(name = "discount_percent", precision = 5, scale = 2)
  var discountPercent: BigDecimal? = null
}
