package com.wenance.common.stream

import java.io.BufferedReader
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.io.InputStream
import java.io.InputStreamReader
import java.nio.ByteBuffer
import java.nio.channels.Channels
import java.nio.charset.Charset
import java.util.stream.Collectors

object StreamUtils {

  fun reader(): StreamReader {
    return READER
  }

  private val READER: StreamReader = object : StreamReader {
    override fun readBytes(inputStream: InputStream, bufferSize: Int): ByteArray {
      return try {
        val readChannel = Channels.newChannel(inputStream)
        var var38: Throwable? = null
        try {
          val outputStream = ByteArrayOutputStream(bufferSize)
          var var6: Throwable? = null
          try {
            val buffer = ByteBuffer.allocate(bufferSize)
            while (readChannel!!.read(buffer) != -1) {
              outputStream.write(buffer.array(), 0, buffer.position())
              buffer.rewind()
            }
            outputStream.toByteArray()
          } catch (var33: Throwable) {
            var6 = var33
            throw var33
          } finally {
            if (var6 != null) {
              try {
                outputStream.close()
              } catch (var32: Throwable) {
                var6.addSuppressed(var32)
              }
            } else {
              outputStream.close()
            }
          }
        } catch (var35: Throwable) {
          var38 = var35
          throw var35
        } finally {
          if (readChannel != null) {
            if (var38 != null) {
              try {
                readChannel.close()
              } catch (var31: Throwable) {
                var38.addSuppressed(var31)
              }
            } else {
              readChannel.close()
            }
          }
        }
      } catch (var37: IOException) {
        val message = String.format("Error reading content from InputStream [%s] into bytes array. | Caused by %s", inputStream, var37)
        throw StreamIOException(message, var37, inputStream, ByteArray::class.java)
      }
    }

    override fun readContent(inputStream: InputStream, charset: Charset): String {
      return try {
        val bufferedReader = BufferedReader(InputStreamReader(inputStream, charset))
        var var18: Throwable? = null
        val var5: String
        try {
          var5 = bufferedReader.lines().collect(Collectors.joining(System.lineSeparator())) as String
        } catch (var15: Throwable) {
          var18 = var15
          throw var15
        } finally {
          if (var18 != null) {
            try {
              bufferedReader.close()
            } catch (var14: Throwable) {
              var18.addSuppressed(var14)
            }
          } else {
            bufferedReader.close()
          }
        }
        var5
      } catch (var17: IOException) {
        val message = String.format("Error reading content from InputStream [%s] into string. | Caused by %s", inputStream, var17)
        throw StreamIOException(message, var17, inputStream, String::class.java)
      }
    }

    override fun readLines(inputStream: InputStream, charset: Charset): List<String> {
      return try {
        val bufferedReader = BufferedReader(InputStreamReader(inputStream, charset))
        var var18: Throwable? = null
        val var5: List<String>
        try {
          var5 = bufferedReader.lines().collect(Collectors.toList()) as List<String>
        } catch (var15: Throwable) {
          var18 = var15
          throw var15
        } finally {
          if (var18 != null) {
            try {
              bufferedReader.close()
            } catch (var14: Throwable) {
              var18!!.addSuppressed(var14)
            }
          } else {
            bufferedReader.close()
          }
        }
        var5
      } catch (var17: IOException) {
        val message = String.format("Error reading content from InputStream [%s] into list of strings. | Caused by %s", inputStream, var17)
        throw StreamIOException(message, var17, inputStream, Array<String>::class.java)
      }
    }
  }
}
