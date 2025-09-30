package com.wenance.common.api.servlet.response

import java.io.ByteArrayOutputStream
import java.io.IOException
import javax.servlet.ServletOutputStream
import javax.servlet.ServletResponse
import javax.servlet.WriteListener

class TeeServletOutputStream(httpServletResponse: ServletResponse) : ServletOutputStream() {

  var underlyingStream: ServletOutputStream? = httpServletResponse.outputStream
  var bosCopy: ByteArrayOutputStream = ByteArrayOutputStream()

  @Throws(IOException::class)
  override fun write(value: Int) {
    underlyingStream?.write(value)
    bosCopy.write(value)
  }

  @Throws(IOException::class)
  override fun write(byteArray: ByteArray) {
    if (underlyingStream == null) {
      return
    }
    write(byteArray, 0, byteArray.size)
  }

  @Throws(IOException::class)
  override fun write(byteArray: ByteArray, offset: Int, length: Int) {
    if (underlyingStream == null) {
      return
    }
    underlyingStream?.write(byteArray, offset, length)
    bosCopy.write(byteArray, offset, length)
  }

  override fun isReady(): Boolean {
    return true
  }

  override fun setWriteListener(writeListener: WriteListener?) {
  }

  @Throws(IOException::class)
  override fun close() {
    super.close()
    // If the servlet accessing the stream is using a writer instead of
    // an OutputStream, it will probably call os.close() before calling
    // writer.close. Thus, the underlying output stream will be called
    // before the data sent to the writer could be flushed.
  }

  @Throws(IOException::class)
  override fun flush() {
    if (underlyingStream == null) {
      return
    }
    underlyingStream?.flush()
    bosCopy.flush()
  }
}
