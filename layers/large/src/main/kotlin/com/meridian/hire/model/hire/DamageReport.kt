package com.meridian.hire.model.hire

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.service.Technician
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "damage_report")
class DamageReport : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "return_receipt_id", nullable = false)
  lateinit var returnReceipt: ReturnReceipt

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "technician_id")
  var technician: Technician? = null

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "status", length = 20)
  var status: String? = null

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "active")
  var active: Boolean? = null
}
