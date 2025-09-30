package com.wenance.common.i18n.message

import java.util.Locale

interface MessageProvider {

  fun getMessage(key: String): String

  fun getMessage(key: String, locale: Locale): String

  fun getMessage(key: String, defaultMessage: String): String

  fun getMessage(key: String, defaultMessage: String, locale: Locale): String

  fun getMessage(key: String, params: List<String>): String

  fun getMessage(key: String, locale: Locale, params: List<String>): String

  fun getMessage(key: String, defaultMessage: String, params: List<String>): String

  fun getMessage(key: String, defaultMessage: String, locale: Locale, params: List<String>): String
}
