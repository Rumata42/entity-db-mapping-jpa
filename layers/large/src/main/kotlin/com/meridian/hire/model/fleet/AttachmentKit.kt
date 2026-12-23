package com.meridian.hire.model.fleet

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "attachment_kit")
class AttachmentKit : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "meter_reading_id", nullable = false)
  lateinit var meterReading: MeterReading

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "status", length = 20)
  var status: String? = null

  @Column(name = "total_amount", nullable = false, precision = 14, scale = 2)
  var totalAmount: BigDecimal = BigDecimal.ZERO

  @Column(name = "rate_percent", precision = 5, scale = 2)
  var ratePercent: BigDecimal? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "remarks", nullable = false, length = 200)
  var remarks: String = ""
}
