package com.wenance.common.utils

enum class PhonePrefix(val prefixes: List<String>) {
  AR(listOf("+549", "+54", "549", "54")),
  ES(listOf("+34", "34")),
  UY(listOf("+598", "+59", "598", "59")),
  MX(listOf("+521", "+52", "521", "52")),
  PE(listOf("+519", "+51", "519", "51"));

  companion object {
    private const val PREFIX_AR = "+549"
    private const val PREFIX_ES = "+34"
    private const val PREFIX_MX = "+521"
    private const val PREFIX_UY = "+598"
    private const val PREFIX_PE = "+519"

    fun validatePrefix(country: Country, phone: String) =
      when (country) {
        Country.AR -> AR.prefixes.any { phone.startsWith(it) }
        Country.ES -> ES.prefixes.any { phone.startsWith(it) }
        Country.MX -> MX.prefixes.any { phone.startsWith(it) }
        Country.UY -> UY.prefixes.any { phone.startsWith(it) }
        Country.PE -> PE.prefixes.any { phone.startsWith(it) }
      }

    fun formatPhone(country: Country, phone: String) =
      when (country) {
        Country.AR -> addPrefix(AR.prefixes, phone, PREFIX_AR)
        Country.ES -> addPrefix(ES.prefixes, phone, PREFIX_ES)
        Country.MX -> addPrefix(MX.prefixes, phone, PREFIX_MX)
        Country.UY -> addPrefix(UY.prefixes, phone, PREFIX_UY)
        Country.PE -> addPrefix(PE.prefixes, phone, PREFIX_PE)
      }

    private fun addPrefix(prefixes: List<String>, phone: String, countryPrefix: String): String {
      prefixes.forEach { prefix ->
        if (phone.startsWith(prefix))
          return phone.replace(prefix, countryPrefix)
      }
      return "$countryPrefix${phone.replaceFirst(Regex("^0+(?!$)"), "")}"
    }

    fun getPhonePrefix(country: Country) =
      when (country) {
        Country.AR -> PREFIX_AR
        Country.ES -> PREFIX_ES
        Country.MX -> PREFIX_MX
        Country.UY -> PREFIX_UY
        Country.PE -> PREFIX_PE
      }
  }
}
