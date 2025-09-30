package com.wenance.common.formatter

interface MessageFormatter {
  fun format(message: String, vararg args: Any): String
}
