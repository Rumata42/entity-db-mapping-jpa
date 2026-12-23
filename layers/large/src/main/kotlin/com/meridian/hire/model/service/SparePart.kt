package com.meridian.hire.model.service

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.billing.Reminder
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "spare_part")
class SparePart : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "reminder_id", nullable = false)
  lateinit var reminder: Reminder

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "certificate_id")
  var certificate: Certificate? = null

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "approved_by", nullable = false, length = 80)
  var approvedBy: String = ""

  @Column(name = "description", length = 500)
  var description: String? = null
}
