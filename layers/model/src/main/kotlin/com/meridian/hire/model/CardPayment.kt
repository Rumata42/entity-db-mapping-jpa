package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.DiscriminatorValue
import jakarta.persistence.Entity


@Entity
@DiscriminatorValue("CARD")
class CardPayment : Payment() {
  @Column(name = "card_last_four", length = 4)
  var cardLastFour: String? = null

  @Column(name = "authorization_ref", length = 64)
  var authorizationRef: String? = null
}
