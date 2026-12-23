package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import jakarta.persistence.UniqueConstraint


@Entity
@Table(name = "tenant", uniqueConstraints = [UniqueConstraint(name = "uk_tenant_code", columnNames = ["code"])])
class Tenant : RecordBase() {
  @Column(nullable = false, length = 20)
  var code: String = ""
}
