package com.meridian.hire.model

import jakarta.persistence.AttributeOverride
import jakarta.persistence.AttributeOverrides
import jakarta.persistence.Column
import jakarta.persistence.Embedded
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import jakarta.persistence.UniqueConstraint

@Entity
@Table(name = "depot", uniqueConstraints = [UniqueConstraint(name = "uk_depot_code", columnNames = ["tenant_id", "depot_code"])])
@AttributeOverride(name = "externalRef", column = Column(name = "depot_code", nullable = false, length = 40))
class Depot : TenantRecord() {
  @Column(nullable = false, length = 100)
  var name: String = ""

  @Column(name = "handling_note", length = 160)
  var handlingNote: String? = null

  @Embedded
  @AttributeOverrides(
    AttributeOverride(name = "street", column = Column(name = "location_street", length = 120)),
    AttributeOverride(name = "postalCode", column = Column(name = "location_postal_code", length = 16)),
    AttributeOverride(name = "coordinates.latitude", column = Column(name = "location_latitude", precision = 10, scale = 6)),
    AttributeOverride(name = "coordinates.longitude", column = Column(name = "location_longitude", precision = 10, scale = 6)),
  )
  var location: PostalAddress = PostalAddress()

  @Embedded
  @AttributeOverrides(
    AttributeOverride(name = "street", column = Column(name = "return_street", length = 120)),
    AttributeOverride(name = "postalCode", column = Column(name = "return_postal_code", length = 16)),
    AttributeOverride(name = "coordinates.latitude", column = Column(name = "return_latitude", precision = 10, scale = 6)),
    AttributeOverride(name = "coordinates.longitude", column = Column(name = "return_longitude", precision = 10, scale = 6)),
  )
  var returnAddress: PostalAddress = PostalAddress()

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "location_country")
  var locationCountry: Country? = null

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "return_country")
  var returnCountry: Country? = null

  @Column(name = "phone_number", length = 32)
  var phoneNumber: String? = null
}
