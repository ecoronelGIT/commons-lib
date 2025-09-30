package com.wenance.common.api.servlet.response

import java.io.IOException
import java.io.OutputStreamWriter
import java.io.PrintWriter
import javax.servlet.ServletOutputStream
import javax.servlet.http.HttpServletResponse
import javax.servlet.http.HttpServletResponseWrapper

class HttpResponseWrapper(response: HttpServletResponse) : HttpServletResponseWrapper(response) {
  private var teeStream: TeeServletOutputStream? = null
  private var teeWriter: PrintWriter? = null

  fun getContent(): String {
    return teeStream?.bosCopy.toString()
  }

  @Throws(IOException::class)
  override fun getWriter(): PrintWriter {
    return teeWriter ?: getTeeWriter()
  }

  private fun getTeeWriter(): PrintWriter {
    teeWriter = PrintWriter(OutputStreamWriter(outputStream))
    return teeWriter!!
  }

  @Throws(IOException::class)
  override fun getOutputStream(): ServletOutputStream {
    return teeStream ?: getTeeStream()
  }

  private fun getTeeStream(): TeeServletOutputStream {
    teeStream = TeeServletOutputStream(response)
    return teeStream!!
  }

  @Throws(IOException::class)
  override fun flushBuffer() {
    teeStream?.flush()
    teeWriter?.flush()
  }
}
