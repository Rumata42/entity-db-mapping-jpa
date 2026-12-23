package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table


@Entity
@Table(name = "country")
class Country {
  @Id
  @Column(length = 2)
  var code: String = ""

  @Column(nullable = false, length = 80)
  var name: String = ""
}
