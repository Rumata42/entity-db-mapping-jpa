package com.meridian.hire.model.admin

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Index
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "audit_entry", indexes = [Index(name = "idx_audit_entry_lookup", columnList = "remarks,weight_kg")])
class AuditEntry : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "role_grant_id", nullable = false)
  lateinit var roleGrant: RoleGrant

  @Column(name = "remarks", nullable = false, length = 200)
  var remarks: String = ""

  @Column(name = "weight_kg", precision = 10, scale = 3)
  var weightKg: BigDecimal? = null

  @Column(name = "starts_on")
  var startsOn: LocalDate? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false
}
