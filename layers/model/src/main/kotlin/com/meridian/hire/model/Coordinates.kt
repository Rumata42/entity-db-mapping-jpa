package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import java.math.BigDecimal

@Embeddable
class Coordinates {
  @Column(precision = 10, scale = 6)
  var latitude: BigDecimal? = null

  @Column(precision = 10, scale = 6)
  var longitude: BigDecimal? = null
}
