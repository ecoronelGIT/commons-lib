package com.wenance.common.utils

enum class Country {
  AR, ES, MX, UY, PE;

  companion object {
    fun isCountryAvailable(country: String) = values().any { it.name == country }

    fun getCountry(country: String) = when (country) {
      AR.name -> AR
      ES.name -> ES
      MX.name -> MX
      UY.name -> UY
      PE.name -> PE
      else -> null
    }
  }
}
