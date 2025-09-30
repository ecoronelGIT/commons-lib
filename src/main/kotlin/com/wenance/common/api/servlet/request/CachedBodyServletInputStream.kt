package com.wenance.common.api.servlet.request

import java.io.ByteArrayInputStream
import java.io.IOException
import java.io.InputStream
import javax.servlet.ReadListener
import javax.servlet.ServletInputStream
import kotlin.jvm.Throws

class CachedBodyServletInputStream : ServletInputStream {
  private var cachedBodyInputStream: InputStream

  constructor(cachedBody: ByteArray) {
    cachedBodyInputStream = ByteArrayInputStream(cachedBody)
  }

  @Throws(IOException::class)
  override fun read(): Int {
    return cachedBodyInputStream.read()
  }

  override fun isFinished(): Boolean {
    return cachedBodyInputStream.available() == 0
  }

  override fun isReady(): Boolean {
    return true
  }

  override fun setReadListener(readListener: ReadListener?) {
  }
}
