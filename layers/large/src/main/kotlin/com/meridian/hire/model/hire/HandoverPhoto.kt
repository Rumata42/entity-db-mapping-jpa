package com.meridian.hire.model.hire

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.party.Tenant
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "handover_photo")
class HandoverPhoto : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "hire_line_id", nullable = false)
  lateinit var hireLine: HireLine

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tenant_id")
  var tenant: Tenant? = null

  @Column(name = "remarks", nullable = false, length = 200)
  var remarks: String = ""

  @Column(name = "reference", nullable = false, length = 40)
  var reference: String = ""

  @Column(name = "status", length = 20)
  var status: String? = null

  @Column(name = "quantity")
  var quantity: Int? = null
}
