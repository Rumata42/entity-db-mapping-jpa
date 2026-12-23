package com.meridian.hire.model

import jakarta.persistence.AttributeOverride
import jakarta.persistence.AttributeOverrides
import jakarta.persistence.CollectionTable
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Embedded
import jakarta.persistence.Entity
import jakarta.persistence.JoinColumn
import jakarta.persistence.OrderColumn
import jakarta.persistence.Table
import jakarta.persistence.UniqueConstraint

@Entity
@Table(name = "warranty_policy", uniqueConstraints = [UniqueConstraint(name = "uk_warranty_code", columnNames = ["policy_code"])])
class WarrantyPolicy : RecordBase() {
  @Column(name = "policy_code", nullable = false, length = 30)
  var policyCode: String = ""

  @Embedded
  @AttributeOverrides(
    AttributeOverride(name = "amount", column = Column(name = "ceiling_amount", nullable = false, precision = 14, scale = 2)),
    AttributeOverride(name = "currency", column = Column(name = "ceiling_currency", nullable = false, length = 3)),
  )
  var ceiling: Money = Money()

  @ElementCollection
  @CollectionTable(name = "warranty_tier", joinColumns = [JoinColumn(name = "policy_id")])
  @OrderColumn(name = "tier_position")
  var tiers: MutableList<CoverageTier> = mutableListOf()
}
