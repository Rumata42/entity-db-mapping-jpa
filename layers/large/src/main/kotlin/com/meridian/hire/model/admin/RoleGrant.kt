package com.meridian.hire.model.admin

import com.meridian.hire.model.RecordBase
import com.meridian.hire.model.transport.FuelReceipt
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import java.math.BigDecimal

@Entity
@Table(name = "role_grant")
class RoleGrant : RecordBase() {
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "user_account_id")
  var userAccount: UserAccount? = null

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "fuel_receipt_id")
  var fuelReceipt: FuelReceipt? = null

  @Column(name = "quantity", nullable = false)
  var quantity: Int = 0

  @Column(name = "title", length = 120)
  var title: String? = null

  @Column(name = "priority")
  var priority: Int? = null

  @Column(name = "approved_by", nullable = false, length = 80)
  var approvedBy: String = ""

  @Column(name = "status", nullable = false, length = 20)
  var status: String = ""

  @Column(name = "weight_kg", precision = 10, scale = 3)
  var weightKg: BigDecimal? = null

  @Column(name = "rate_percent", nullable = false, precision = 5, scale = 2)
  var ratePercent: BigDecimal = BigDecimal.ZERO
}
