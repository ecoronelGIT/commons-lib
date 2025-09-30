package com.wenance.common.i18n.enums

enum class LanguageEnum(val language: String) {
  AR("es-AR"),
  ES("es-ES");

  companion object {
    fun byCountry(country: String) = valueOf(country)
  }
}
