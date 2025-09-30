package com.wenance.common.serialization

import java.io.File
import java.io.OutputStream
import java.io.Writer

interface Serializer {

  fun toString(value: Any): String

  fun toBytes(value: Any): ByteArray

  fun serialize(value: Any, outputStream: OutputStream)

  fun serialize(value: Any, writer: Writer)

  fun serialize(value: Any, file: File)
}
