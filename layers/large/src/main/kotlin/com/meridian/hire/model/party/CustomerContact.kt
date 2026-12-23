package com.meridian.hire.model.party

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.Instant
import java.time.LocalDate

@Entity
@Table(name = "customer_contact")
class CustomerContact : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "recorded_at")
  var recordedAt: Instant? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""

  @Column(name = "starts_on")
  var startsOn: LocalDate? = null
}
