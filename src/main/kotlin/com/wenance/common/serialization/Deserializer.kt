package com.wenance.common.serialization

import java.io.File
import java.io.InputStream
import java.io.Reader

interface Deserializer {

  fun <T> fromString(value: String, destinationClass: Class<T>): T

  fun <T> fromBytes(value: ByteArray, destinationClass: Class<T>): T

  fun <T> deserialize(value: InputStream, destinationClass: Class<T>): T

  fun <T> deserialize(value: Reader, destinationClass: Class<T>): T

  fun <T> deserialize(value: File, destinationClass: Class<T>): T
}
