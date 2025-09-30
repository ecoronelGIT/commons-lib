package com.wenance.common.api.servlet.request

import java.io.BufferedReader
import java.io.ByteArrayInputStream
import java.io.IOException
import java.io.InputStreamReader
import javax.servlet.ServletInputStream
import javax.servlet.http.HttpServletRequest
import javax.servlet.http.HttpServletRequestWrapper
import kotlin.jvm.Throws
import org.springframework.util.StreamUtils

class CachedBodyHttpServletRequest : HttpServletRequestWrapper {
  private var cachedBody: ByteArray

  constructor(request: HttpServletRequest) : super(request) {
    cachedBody = StreamUtils.copyToByteArray(request.inputStream)
  }

  @Throws(IOException::class)
  override fun getInputStream(): ServletInputStream {
    return CachedBodyServletInputStream(cachedBody)
  }

  @Throws(IOException::class)
  override fun getReader(): BufferedReader {
    val byteArrayInputStream = ByteArrayInputStream(cachedBody)
    return BufferedReader(InputStreamReader(byteArrayInputStream))
  }
}
