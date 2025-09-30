package com.wenance.common.serialization

import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.PropertyNamingStrategies
import com.fasterxml.jackson.databind.SerializationFeature
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import java.io.Reader
import java.io.Writer
import java.util.TimeZone

class JacksonJsonSerializer : JsonSerializer {
  var mapper: ObjectMapper

  constructor() {
    mapper = ObjectMapper()
    mapper.propertyNamingStrategy = PropertyNamingStrategies.SNAKE_CASE
    // mapper.configure(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS, true)
    mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
    mapper.configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true)
    mapper.configure(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT, true)
    mapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
    mapper.setTimeZone(TimeZone.getDefault())
  }

  constructor(mapper: ObjectMapper) {
    this.mapper = mapper
  }

  override fun <T> fromString(value: String, destinationClass: Class<T>): T {
    return try {
      mapper.readValue(value, destinationClass)
    } catch (var5: IOException) {
      val message = String.format("Error de-serializing instance of [%s] from string. | Caused by %s", destinationClass.name, var5)
      throw SerializationException(message, var5, value, destinationClass)
    }
  }

  override fun <T> fromBytes(value: ByteArray, destinationClass: Class<T>): T {
    return try {
      mapper.readValue(value, destinationClass)
    } catch (var5: IOException) {
      val message = String.format("Error de-serializing instance of [%s] from bytes. | Caused by %s", destinationClass.name, var5)
      throw SerializationException(message, var5, value, destinationClass)
    }
  }

  override fun <T> deserialize(value: InputStream, destinationClass: Class<T>): T {
    return try {
      mapper.readValue(value, destinationClass)
    } catch (var5: IOException) {
      val message = String.format("Error de-serializing instance of [%s] from input stream. | Caused by %s", destinationClass.name, var5)
      throw SerializationException(message, var5, value, destinationClass)
    }
  }

  override fun <T> deserialize(value: Reader, destinationClass: Class<T>): T {
    return try {
      mapper.readValue(value, destinationClass)
    } catch (var5: IOException) {
      val message = String.format("Error de-serializing instance of [%s] from reader. | Caused by %s", destinationClass.name, var5)
      throw SerializationException(message, var5, value, destinationClass)
    }
  }

  override fun <T> deserialize(value: File, destinationClass: Class<T>): T {
    return try {
      mapper.readValue(value, destinationClass)
    } catch (var5: IOException) {
      val message = String.format("Error de-serializing instance of [%s] from file. | Caused by %s", destinationClass.name, var5)
      throw SerializationException(message, var5, value, destinationClass)
    }
  }

  override fun toString(value: Any): String {
    return try {
      mapper.writeValueAsString(value)
    } catch (var4: IOException) {
      val message = String.format("Error serializing object %s into string. | Caused by %s", value, var4)
      throw SerializationException(message, var4, value, String::class.java)
    }
  }

  override fun toBytes(value: Any): ByteArray {
    return try {
      mapper.writeValueAsBytes(value)
    } catch (var4: IOException) {
      val message = String.format("Error serializing object %s into bytes. | Caused by %s", value, var4)
      throw SerializationException(message, var4, value, ByteArray::class.java)
    }
  }

  override fun serialize(value: Any, outputStream: OutputStream) {
    try {
      mapper.writeValue(outputStream, value)
    } catch (var5: IOException) {
      val message = String.format("Error serializing object %s into output stream. | Caused by %s", value, var5)
      throw SerializationException(message, var5, value, outputStream)
    }
  }

  override fun serialize(value: Any, writer: Writer) {
    try {
      mapper.writeValue(writer, value)
    } catch (var5: IOException) {
      val message = String.format("Error serializing object %s into writer. | Caused by %s", value, var5)
      throw SerializationException(message, var5, value, writer)
    }
  }

  override fun serialize(value: Any, file: File) {
    try {
      mapper.writeValue(file, value)
    } catch (var5: IOException) {
      val message = String.format("Error serializing object %s into file. | Caused by %s", value, var5)
      throw SerializationException(message, var5, value, file)
    }
  }
}
