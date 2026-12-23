package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import jakarta.persistence.UniqueConstraint

@Entity
@Table(name = "customer", uniqueConstraints = [UniqueConstraint(name = "uk_customer_ref", columnNames = ["tenant_id", "external_ref"])])
class Customer : TenantRecord() {
  @Column(name = "display_name", nullable = false, length = 120)
  var displayName: String = ""

  @Column(name = "contact_email", length = 180)
  var contactEmail: String? = null

  @Column(name = "preferred_locale", length = 12)
  var preferredLocale: String? = null

  @Column(name = "mobile_number", length = 40)
  var mobileNumber: String? = null
}
