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
@Table(name = "payment")
class Payment : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "invoice_id")
  var invoice: Invoice? = null

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "rate_percent", precision = 5, scale = 2)
  var ratePercent: BigDecimal? = null

  @Column(name = "priority")
  var priority: Int? = null

  @Column(name = "title", length = 120)
  var title: String? = null
}
