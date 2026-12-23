package com.meridian.hire.model

import jakarta.persistence.AttributeOverride
import jakarta.persistence.AttributeOverrides
import jakarta.persistence.Column
import jakarta.persistence.Convert
import jakarta.persistence.Embedded
import jakarta.persistence.Entity
import jakarta.persistence.Inheritance
import jakarta.persistence.InheritanceType
import jakarta.persistence.Table
import jakarta.persistence.UniqueConstraint

@Entity
@Table(name = "asset", uniqueConstraints = [UniqueConstraint(name = "uk_asset_serial", columnNames = ["serial_number"])])
@Inheritance(strategy = InheritanceType.JOINED)
abstract class Asset : TenantRecord() {
  @Column(name = "serial_number", nullable = false, length = 60)
  var serialNumber: String = ""

  @Column(name = "display_name", nullable = false, length = 160)
  var displayName: String = ""

  @Embedded
  @AttributeOverrides(
    AttributeOverride(name = "amount", column = Column(name = "purchase_amount", precision = 14, scale = 2, nullable = false)),
    AttributeOverride(name = "currency", column = Column(name = "purchase_currency", length = 3, nullable = false)),
  )
  var purchasePrice: Money = Money()

  @Convert(converter = ConditionConverter::class)
  @Column(name = "condition_code", nullable = false, length = 1)
  var condition: AssetCondition = AssetCondition.GOOD
}
