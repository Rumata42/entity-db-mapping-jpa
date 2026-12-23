package com.meridian.hire.model.admin

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.transport.Trailer
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.time.LocalDate

@Entity
@Table(name = "user_account")
class UserAccount : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "trailer_id", nullable = false)
  lateinit var trailer: Trailer

  @Column(name = "starts_on", nullable = false)
  var startsOn: LocalDate = LocalDate.EPOCH

  @Column(name = "description", nullable = false, length = 500)
  var description: String = ""

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""
}
