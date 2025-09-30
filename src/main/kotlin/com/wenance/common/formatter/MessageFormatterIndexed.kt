package com.wenance.common.formatter

class MessageFormatterIndexed : MessageFormatter {

  override fun format(message: String, vararg args: Any): String {
    var returnMessage = ""
    for (index in args.indices) {
      returnMessage = message.replace("{$index}", args[index].toString())
    }
    return returnMessage
  }
}
