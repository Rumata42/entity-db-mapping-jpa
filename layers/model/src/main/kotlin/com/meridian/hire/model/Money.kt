package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import java.math.BigDecimal

@Embeddable
class Money {
  @Column(precision = 14, scale = 2, nullable = false)
  var amount: BigDecimal = BigDecimal.ZERO

  @Column(length = 3, nullable = false)
  var currency: String = "EUR"
}
