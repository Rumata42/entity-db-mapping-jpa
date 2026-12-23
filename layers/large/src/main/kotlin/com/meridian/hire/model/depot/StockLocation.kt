package com.meridian.hire.model.depot

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.fleet.Attachment
import com.meridian.hire.model.fleet.InspectionFinding
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "stock_location")
class StockLocation : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "inspection_finding_id", nullable = false)
  lateinit var inspectionFinding: InspectionFinding

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "attachment_id")
  var attachment: Attachment? = null

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "approved_by", nullable = false, length = 80)
  var approvedBy: String = ""

  @Column(name = "reference", length = 40)
  var reference: String? = null

  @Column(name = "active")
  var active: Boolean? = null

  @Column(name = "rate_percent", nullable = false, precision = 5, scale = 2)
  var ratePercent: BigDecimal = BigDecimal.ZERO

  @Column(name = "starts_on")
  var startsOn: LocalDate? = null
}
