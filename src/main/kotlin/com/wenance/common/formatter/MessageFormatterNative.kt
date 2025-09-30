package com.wenance.common.formatter

class MessageFormatterNative : MessageFormatter {

  override fun format(message: String, vararg args: Any): String = String.format(message, args)
}
