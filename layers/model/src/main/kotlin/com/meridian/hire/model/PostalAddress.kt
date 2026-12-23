package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import jakarta.persistence.Embedded

@Embeddable
class PostalAddress {
  @Column(length = 120)
  var street: String? = null

  @Column(name = "postal_code", length = 16)
  var postalCode: String? = null

  @Embedded
  var coordinates: Coordinates = Coordinates()
}
