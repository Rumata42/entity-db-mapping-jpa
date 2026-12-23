package com.meridian.hire.model.billing

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.hire.DamageReport
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "credit_note")
class CreditNote : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "invoice_id")
  var invoice: Invoice? = null

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "damage_report_id", nullable = false)
  lateinit var damageReport: DamageReport

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "starts_on")
  var startsOn: LocalDate? = null

  @Column(name = "weight_kg", nullable = false, precision = 10, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""

  @Column(name = "reference", nullable = false, length = 40)
  var reference: String = ""
}
