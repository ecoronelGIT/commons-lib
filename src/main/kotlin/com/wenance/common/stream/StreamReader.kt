package com.wenance.common.stream

import java.io.InputStream
import java.nio.charset.Charset
import java.nio.charset.StandardCharsets

interface StreamReader {

  fun readBytes(inputStream: InputStream): ByteArray {
    return this.readBytes(inputStream, 2048)
  }

  fun readBytes(inputStream: InputStream, bufferSize: Int): ByteArray

  fun readContent(inputStream: InputStream): String {
    return this.readContent(inputStream, StandardCharsets.UTF_8)
  }

  fun readContent(inputStream: InputStream, charset: Charset): String

  fun readLines(inputStream: InputStream): List<String> {
    return this.readLines(inputStream, StandardCharsets.UTF_8)
  }

  fun readLines(inputStream: InputStream, charset: Charset): List<String>
}
