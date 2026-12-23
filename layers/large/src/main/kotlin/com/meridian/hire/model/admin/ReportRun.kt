package com.meridian.hire.model.admin

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "report_run")
class ReportRun : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "webhook_target_id")
  var webhookTarget: WebhookTarget? = null

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "user_role_id", nullable = false)
  lateinit var userRole: UserRole

  @Column(name = "sequence_number", nullable = false)
  var sequenceNumber: Int = 0

  @Column(name = "description", length = 500)
  var description: String? = null

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""

  @Column(name = "total_amount", nullable = false, precision = 14, scale = 2)
  var totalAmount: BigDecimal = BigDecimal.ZERO

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "finished_at")
  var finishedAt: Instant? = null
}
