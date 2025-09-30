package com.wenance.common.feign.interceptor

import com.wenance.common.stream.StreamUtils
import feign.Response
import feign.codec.ErrorDecoder
import org.slf4j.LoggerFactory

open class FeignErrorDecoder(
  private val feignLoggerApplication: String,
  private val clientErrorHandler: ClientErrorHandler
) : ErrorDecoder {
  private val logger = LoggerFactory.getLogger(this.javaClass)

  override fun decode(methodKey: String?, response: Response): RuntimeException {
    val body = StreamUtils.reader().readContent(response.body().asInputStream())
    logger.error("--$feignLoggerApplication --FeignErrorDecoder.decode --methodKey: [{$methodKey}] --body [{$body}] --status [{${response.status()}}]")

    return clientErrorHandler.handleError(methodKey, body, response)
  }
}
