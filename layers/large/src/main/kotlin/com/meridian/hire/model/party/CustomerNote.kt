package com.meridian.hire.model.party

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "customer_note")
class CustomerNote : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "region_id")
  var region: Region? = null

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tenant_id")
  var tenant: Tenant? = null

  @Column(name = "title", nullable = false, length = 120)
  var title: String = ""

  @Column(name = "approved_by", length = 80)
  var approvedBy: String? = null

  @Column(name = "quantity")
  var quantity: Int? = null

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""

  @Column(name = "reference", length = 40)
  var reference: String? = null

  @Column(name = "source_system", length = 30)
  var sourceSystem: String? = null

  @Column(name = "remarks", length = 200)
  var remarks: String? = null

  @Column(name = "sequence_number", nullable = false)
  var sequenceNumber: Int = 0
}
