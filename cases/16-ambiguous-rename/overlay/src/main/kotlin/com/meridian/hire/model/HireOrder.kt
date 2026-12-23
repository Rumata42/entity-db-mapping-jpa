package com.meridian.hire.model

import jakarta.persistence.CascadeType
import jakarta.persistence.CollectionTable
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.Index
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import java.time.Instant
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes

enum class HireState { DRAFT, CONFIRMED, RETURNED, CANCELLED }

@Entity
@Table(name = "hire_order", indexes = [Index(name = "idx_hire_state_placed", columnList = "state,placed_at")])
class HireOrder : TenantRecord() {
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "customer_id", nullable = false)
  lateinit var customer: Customer

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "depot_id", nullable = false)
  lateinit var depot: Depot

  @Enumerated(EnumType.STRING)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  @Column(nullable = false, length = 20)
  var state: HireState = HireState.DRAFT

  @Column(name = "placed_at", nullable = false)
  var placedAt: Instant = Instant.EPOCH

  @Column(name = "requested_at")
  var requestedAt: Instant? = null

  @OneToMany(mappedBy = "order", cascade = [CascadeType.ALL], orphanRemoval = true)
  var lines: MutableList<HireLine> = mutableListOf()

  @ElementCollection
  @CollectionTable(name = "hire_order_tags", joinColumns = [JoinColumn(name = "order_id")])
  @Column(name = "tag", length = 40, nullable = false)
  var tags: MutableSet<String> = mutableSetOf()

  @Column(name = "dispatch_comment", length = 200)
  var dispatchComment: String? = null

  @Column(name = "dropoff_instructions", length = 200)
  var dropoffInstructions: String? = null

  @Column(name = "collection_instructions", length = 200)
  var collectionInstructions: String? = null
}
