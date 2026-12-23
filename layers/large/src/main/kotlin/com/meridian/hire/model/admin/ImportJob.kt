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
@Table(name = "import_job")
class ImportJob : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "report_template_id")
  var reportTemplate: ReportTemplate? = null

  @Column(name = "quantity")
  var quantity: Int? = null

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "recorded_at", nullable = false)
  var recordedAt: Instant = Instant.EPOCH

  @Column(name = "weight_kg", precision = 10, scale = 3)
  var weightKg: BigDecimal? = null

  @Column(name = "approved_by", length = 80)
  var approvedBy: String? = null

  @Column(name = "remarks", length = 200)
  var remarks: String? = null
}
