package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Embedded
import jakarta.persistence.Entity
import jakarta.persistence.Inheritance
import jakarta.persistence.InheritanceType


@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
abstract class RatePlan : RecordBase() {
  @Column(nullable = false, length = 60)
  var label: String = ""

  @Embedded
  var charge: Money = Money()
}
