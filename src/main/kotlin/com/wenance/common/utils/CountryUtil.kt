package com.wenance.common.utils

import org.springframework.web.context.request.ServletWebRequest
import org.springframework.web.context.request.WebRequest

object CountryUtil {
  private const val COUNTRY_INDEX = 1
  private const val DELIMITER = "/"

  val DEFAULT_COUNTRY = Country.AR.name

  fun getCountryFromPath(request: WebRequest): String? {
    val country = (request as ServletWebRequest).request.requestURI
      .replace(request.contextPath, "").split(DELIMITER).getOrNull(COUNTRY_INDEX)

    return country?.let { if (Country.isCountryAvailable(country)) it else null }
  }
}
