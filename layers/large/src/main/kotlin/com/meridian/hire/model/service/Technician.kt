package com.meridian.hire.model.service

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.billing.CreditNote
import com.meridian.hire.model.billing.TaxRate
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

@Entity
@Table(name = "technician")
class Technician : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "credit_note_id", nullable = false)
  lateinit var creditNote: CreditNote

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tax_rate_id", nullable = false)
  lateinit var taxRate: TaxRate

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tenant_id")
  var tenant: Tenant? = null

  @Column(name = "starts_on")
  var startsOn: LocalDate? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH

  @Column(name = "total_amount", nullable = false, precision = 14, scale = 2)
  var totalAmount: BigDecimal = BigDecimal.ZERO

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "weight_kg", precision = 10, scale = 3)
  var weightKg: BigDecimal? = null
}
