package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.DiscriminatorValue
import jakarta.persistence.Entity

@Entity
@DiscriminatorValue("VOUCHER")
class VoucherPayment : Payment() {
  @Column(name = "voucher_code", length = 30)
  var voucherCode: String? = null

  @Column(name = "campaign", length = 60)
  var campaign: String? = null
}
