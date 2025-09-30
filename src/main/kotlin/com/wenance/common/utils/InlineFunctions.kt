package com.wenance.common.utils

import org.slf4j.Logger
import org.slf4j.LoggerFactory

object InlineFunctions {

  inline fun <reified T : Any> Any.cast(): T {
    return this as T
  }

  inline fun <reified T> loggerFor(): Logger = LoggerFactory.getLogger(T::class.java)
}
