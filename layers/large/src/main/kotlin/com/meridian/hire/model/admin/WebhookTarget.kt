package com.meridian.hire.model.admin

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "webhook_target")
class WebhookTarget : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "role_grant_id", nullable = false)
  lateinit var roleGrant: RoleGrant

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_role_id")
  var userRole: UserRole? = null

  @Column(name = "total_amount", precision = 14, scale = 2)
  var totalAmount: BigDecimal? = null

  @Column(name = "status", length = 20)
  var status: String? = null

  @Column(name = "sequence_number", nullable = false)
  var sequenceNumber: Int = 0

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""
}
