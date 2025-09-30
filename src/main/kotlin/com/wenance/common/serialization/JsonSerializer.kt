package com.wenance.common.serialization

interface JsonSerializer : Serializer, Deserializer {

  fun <T> convert(value: Any, destinationClass: Class<T>): T = fromString(this.toString(value), destinationClass)
}
