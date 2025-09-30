package com.wenance.common.i18n.message

import com.wenance.common.formatter.MessageFormatter
import com.wenance.common.formatter.MessageFormatterPlaceHolder
import java.util.Locale
import java.util.MissingResourceException
import java.util.ResourceBundle

class ResourceBundleMessageProvider : MessageProvider {

  private var formatter: MessageFormatter = MessageFormatterPlaceHolder()
  private var bundleName: String = DEFAULT_BUNDLE_NAME
  private var defaultLocale: Locale = Locale.getDefault()

  constructor() {}

  constructor(bundleName: String) {
    this.bundleName = bundleName
  }

  constructor(locale: Locale) {
    this.defaultLocale = locale
  }

  constructor(bundleName: String, defaultLocale: Locale) {
    this.bundleName = bundleName
    this.defaultLocale = defaultLocale
  }

  override fun getMessage(key: String): String {
    return try {
      ResourceBundle.getBundle(bundleName, defaultLocale).getString(key)
    } catch (ex: MissingResourceException) {
      val message = String.format("Cannot retrieve key %s for locale %s", key, defaultLocale)
      throw MessageException(message, ex, key, defaultLocale, arrayOf(0))
    }
  }

  override fun getMessage(key: String, locale: Locale): String {
    return try {
      ResourceBundle.getBundle(bundleName, locale).getString(key)
    } catch (ex: MissingResourceException) {
      val message = String.format("Cannot retrieve key %s for locale %s", key, locale)
      throw MessageException(message, ex, key, locale, arrayOf(0))
    }
  }

  override fun getMessage(key: String, defaultMessage: String): String {
    return try {
      ResourceBundle.getBundle(bundleName, defaultLocale).getString(key)
    } catch (ex: MissingResourceException) {
      defaultMessage
    }
  }

  override fun getMessage(key: String, params: List<String>): String {
    return try {
      formatter.format(ResourceBundle.getBundle(bundleName, defaultLocale).getString(key), params)
    } catch (ex: MissingResourceException) {
      val message = String.format("Cannot retrieve key %s for locale %s", key, defaultLocale)
      throw MessageException(message, ex, key, defaultLocale, params)
    }
  }

  override fun getMessage(key: String, locale: Locale, params: List<String>): String {
    return try {
      formatter.format(ResourceBundle.getBundle(bundleName, locale).getString(key), params)
    } catch (ex: MissingResourceException) {
      val message = String.format("Cannot retrieve key %s for locale %s", key, locale)
      throw MessageException(message, ex, key, locale, params)
    }
  }

  override fun getMessage(key: String, defaultMessage: String, locale: Locale): String {
    return try {
      ResourceBundle.getBundle(bundleName, locale).getString(key)
    } catch (ex: MissingResourceException) {
      defaultMessage
    }
  }

  override fun getMessage(key: String, defaultMessage: String, params: List<String>): String {
    return try {
      formatter.format(ResourceBundle.getBundle(bundleName, defaultLocale).getString(key), params)
    } catch (ex: MissingResourceException) {
      formatter.format(defaultMessage, params)
    }
  }

  override fun getMessage(key: String, defaultMessage: String, locale: Locale, params: List<String>): String {
    return try {
      formatter.format(ResourceBundle.getBundle(bundleName, locale).getString(key), params)
    } catch (ex: MissingResourceException) {
      formatter.format(defaultMessage, params)
    }
  }

  private companion object {
    private const val DEFAULT_BUNDLE_NAME = "i18n/messages"
  }
}
