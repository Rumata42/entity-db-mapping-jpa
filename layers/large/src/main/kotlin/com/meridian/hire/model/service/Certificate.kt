package com.meridian.hire.model.service

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.billing.Payment
import com.meridian.hire.model.billing.Reminder
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "certificate")
class Certificate : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "reminder_id")
  var reminder: Reminder? = null

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "payment_id")
  var payment: Payment? = null

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tenant_id")
  var tenant: Tenant? = null

  @Column(name = "remarks", length = 200)
  var remarks: String? = null

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH

  @Column(name = "rate_percent", precision = 5, scale = 2)
  var ratePercent: BigDecimal? = null

  @Column(name = "weight_kg", nullable = false, precision = 10, scale = 3)
  var weightKg: BigDecimal = BigDecimal.ZERO
}
