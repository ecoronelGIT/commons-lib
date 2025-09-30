package com.wenance.common.formatter

import java.util.regex.Matcher
import java.util.regex.Pattern

class MessageFormatterPlaceHolder : MessageFormatter {

  override fun format(message: String, vararg args: Any): String {
    val matcher = Pattern.compile(DEFAULT_PLACEHOLDER_REGEX).matcher(message)
    val sb = StringBuffer()
    var index = 0
    while (matcher.find() && index < args.size) {
      matcher.appendReplacement(sb, Matcher.quoteReplacement(args[index].toString()))
      index++
    }
    return matcher.appendTail(sb).toString()
  }

  private companion object {
    const val DEFAULT_PLACEHOLDER_REGEX = "\\{\\}"
  }
}
