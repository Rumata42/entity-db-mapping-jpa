package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table


@Entity
@Table(name = "weekly_rate")
class WeeklyRate : RatePlan() {
  @Column(name = "weekend_included", nullable = false)
  var weekendIncluded: Boolean = true
}
