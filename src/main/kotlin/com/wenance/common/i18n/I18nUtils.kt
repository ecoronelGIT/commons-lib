package com.wenance.common.i18n

import com.wenance.common.i18n.message.MessageProvider
import java.util.Locale

object I18nUtils {

  private lateinit var messageProvider: MessageProvider

  fun setMessageProvider(messageProvider: MessageProvider) {
    I18nUtils.messageProvider = messageProvider
  }

  fun getMessageByCountry(key: String, country: String): String {
    return this.getMessage(key, I18nLocaleUtil.getLocale(country))
  }

  fun getMessageByCountry(key: String, country: String, params: List<String>): String {
    return this.getMessage(key, I18nLocaleUtil.getLocale(country), params)
  }

  fun getMessage(key: String): String {
    return messageProvider.getMessage(key)
  }

  fun getMessage(key: String, locale: Locale): String {
    return messageProvider.getMessage(key, locale)
  }

  fun getMessage(key: String, defaultMessage: String): String {
    return messageProvider.getMessage(key, defaultMessage)
  }

  fun getMessage(key: String, defaultMessage: String, locale: Locale): String {
    return messageProvider.getMessage(key, defaultMessage, locale)
  }

  fun getMessage(key: String, params: List<String>): String {
    return messageProvider.getMessage(key, params)
  }

  fun getMessage(key: String, locale: Locale, params: List<String>): String {
    return messageProvider.getMessage(key, locale, params)
  }

  fun getMessage(key: String, defaultMessage: String, params: List<String>): String {
    return messageProvider.getMessage(key, defaultMessage, params)
  }

  fun getMessage(key: String, defaultMessage: String, locale: Locale, params: List<String>): String {
    return messageProvider.getMessage(key, defaultMessage, locale, params)
  }
}
