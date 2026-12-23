package com.meridian.hire.model

import jakarta.persistence.AttributeConverter
import jakarta.persistence.Converter


enum class AssetCondition { GOOD, SERVICE, RETIRED }

@Converter
class ConditionConverter : AttributeConverter<AssetCondition, String> {
  override fun convertToDatabaseColumn(value: AssetCondition?): String? = when (value) {
    AssetCondition.GOOD -> "G"
    AssetCondition.SERVICE -> "S"
    AssetCondition.RETIRED -> "R"
    null -> null
  }

  override fun convertToEntityAttribute(value: String?): AssetCondition? = when (value) {
    "G" -> AssetCondition.GOOD
    "S" -> AssetCondition.SERVICE
    "R" -> AssetCondition.RETIRED
    null -> null
    else -> error("Unknown condition: $value")
  }
}
