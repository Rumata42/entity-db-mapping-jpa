package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table
import jakarta.persistence.UniqueConstraint

@Entity
@Table(name = "label", uniqueConstraints = [UniqueConstraint(name = "uk_label_name", columnNames = ["name"])])
class Label : RecordBase() {
  @Column(nullable = false, length = 50)
  var name: String = ""
}
