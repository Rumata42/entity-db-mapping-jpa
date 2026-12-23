package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.DiscriminatorValue
import jakarta.persistence.Entity


@Entity
@DiscriminatorValue("TRANSFER")
class TransferPayment : Payment() {
  @Column(name = "bank_reference", length = 80)
  var bankReference: String? = null
}
