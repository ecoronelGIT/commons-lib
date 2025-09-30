package com.wenance.common.i18n

import com.wenance.common.i18n.enums.LanguageEnum
import java.util.Locale

object I18nLocaleUtil {

  fun getLocale(country: String): Locale {
    return Locale.forLanguageTag(getLanguage(country))
  }

  fun getLocal(languageEnum: LanguageEnum): Locale = Locale.forLanguageTag(languageEnum.language)

  private fun getLanguage(country: String) = LanguageEnum.byCountry(country).language
}
