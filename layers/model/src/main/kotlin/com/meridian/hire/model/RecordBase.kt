package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.MappedSuperclass
import jakarta.persistence.SequenceGenerator
import jakarta.persistence.Version


@MappedSuperclass
abstract class RecordBase {
  @Id
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "record_ids")
  @SequenceGenerator(name = "record_ids", sequenceName = "record_ids", allocationSize = 1)
  var id: Long? = null

  @Version
  @Column(nullable = false)
  var version: Long = 0
}
