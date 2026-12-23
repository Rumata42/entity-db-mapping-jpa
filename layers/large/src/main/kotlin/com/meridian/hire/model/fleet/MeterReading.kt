package com.meridian.hire.model.fleet

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.party.SupplierContact
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "meter_reading")
class MeterReading : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "supplier_contact_id", nullable = false)
  lateinit var supplierContact: SupplierContact

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "tenant_id", nullable = false)
  lateinit var tenant: Tenant

  @Column(name = "sequence_number", nullable = false)
  var sequenceNumber: Int = 0

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "approved_by", length = 80)
  var approvedBy: String? = null

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "priority")
  var priority: Int? = null

  @Column(name = "active", nullable = false)
  var active: Boolean = false

  @Column(name = "source_system", nullable = false, length = 30)
  var sourceSystem: String = ""
}
