package com.wenance.common.serialization

import com.google.gson.Gson
import java.io.File
import java.io.InputStream
import java.io.OutputStream
import java.io.Reader
import java.io.Writer

object JsonUtils {
  private lateinit var jsonSerializer: JsonSerializer
  private val gson = Gson()

  fun setJsonSerializer(jsonSerializer: JsonSerializer) {
    JsonUtils.jsonSerializer = jsonSerializer
  }

  inline fun <reified T> fromString(jsonString: String): T = fromString(jsonString, T::class.java)

  fun <T> fromString(jsonString: String, destinationClass: Class<T>): T = jsonSerializer.fromString(jsonString, destinationClass)

  fun <T> fromMap(jsonMap: Any, destinationClass: Class<T>): T = jsonSerializer.fromString(gson.toJson(jsonMap).toString(), destinationClass)

  fun <T> fromBytes(bytes: ByteArray, destinationClass: Class<T>): T = jsonSerializer.fromBytes(bytes, destinationClass)

  fun <T> deserialize(inputStream: InputStream, destinationClass: Class<T>): T = jsonSerializer.deserialize(inputStream, destinationClass)

  fun <T> deserialize(reader: Reader, destinationClass: Class<T>): T = jsonSerializer.deserialize(reader, destinationClass)

  fun <T> deserialize(file: File, destinationClass: Class<T>): T = jsonSerializer.deserialize(file, destinationClass)

  fun toString(value: Any): String = jsonSerializer.toString(value)

  fun toBytes(value: Any): ByteArray = jsonSerializer.toBytes(value)

  fun serialize(value: Any, outputStream: OutputStream) {
    jsonSerializer.serialize(value, outputStream)
  }

  fun serialize(value: Any, writer: Writer) {
    jsonSerializer.serialize(value, writer)
  }

  fun serialize(value: Any, file: File) {
    jsonSerializer.serialize(value, file)
  }

  fun <T> convert(value: Any, destinationClass: Class<T>): T = jsonSerializer.convert(value, destinationClass)
}
