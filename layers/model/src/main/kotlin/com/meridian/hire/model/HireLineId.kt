package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import java.io.Serializable

@Embeddable
data class HireLineId(
  @Column(name = "order_id") var orderId: Long = 0,
  @Column(name = "line_number") var lineNumber: Int = 0,
) : Serializable
