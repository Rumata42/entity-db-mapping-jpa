package com.meridian.hire.model.transport

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.service.Certificate
import com.meridian.hire.model.service.SparePart
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import jakarta.persistence.UniqueConstraint
import java.math.BigDecimal
import java.time.LocalDate

@Entity
@Table(name = "carrier", uniqueConstraints = [UniqueConstraint(name = "uk_carrier_code", columnNames = ["carrier_code"])])
class Carrier : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "certificate_id", nullable = false)
  lateinit var certificate: Certificate

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "spare_part_id", nullable = false)
  lateinit var sparePart: SparePart

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "priority", nullable = false)
  var priority: Int = 0

  @Column(name = "total_amount", precision = 14, scale = 2)
  var totalAmount: BigDecimal? = null

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""

  @Column(name = "rate_percent", nullable = false, precision = 5, scale = 2)
  var ratePercent: BigDecimal = BigDecimal.ZERO

  @Column(name = "carrier_code", length = 12)
  var carrierCode: String? = null
}
