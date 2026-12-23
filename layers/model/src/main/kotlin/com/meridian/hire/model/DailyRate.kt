package com.meridian.hire.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Table


@Entity
@Table(name = "daily_rate")
class DailyRate : RatePlan() {
  @Column(name = "included_hours", nullable = false)
  var includedHours: Int = 8
}
