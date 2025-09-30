package com.wenance.common.i18n.message

import java.util.Locale

class MessageException : RuntimeException {
  private var key: String
  private var locale: Locale
  private var params: Any

  constructor(cause: Throwable, key: String, locale: Locale, vararg params: Any) : super(cause) {
    this.key = key
    this.locale = locale
    this.params = params
  }

  constructor(message: String, cause: Throwable, key: String, locale: Locale, vararg params: Any) : super(message, cause) {
    this.key = key
    this.locale = locale
    this.params = params
  }
}
