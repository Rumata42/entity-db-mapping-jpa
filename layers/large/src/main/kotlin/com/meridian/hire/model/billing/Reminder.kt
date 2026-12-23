package com.meridian.hire.model.billing

import com.meridian.hire.model.RecordBase
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

@Entity
@Table(name = "reminder")
class Reminder : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "credit_note_id", nullable = false)
  lateinit var creditNote: CreditNote

  @Column(name = "approved_by", length = 80)
  var approvedBy: String? = null

  @Column(name = "remarks", nullable = false, length = 200)
  var remarks: String = ""

  @Column(name = "sequence_number")
  var sequenceNumber: Int? = null

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""

  @Column(name = "reference", nullable = false, length = 40)
  var reference: String = ""
}
