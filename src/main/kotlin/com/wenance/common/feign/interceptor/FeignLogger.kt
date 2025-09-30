package com.wenance.common.feign.interceptor

import com.wenance.common.stream.StreamUtils
import feign.Logger
import feign.Response
import java.io.ByteArrayInputStream
import org.apache.commons.io.IOUtils
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component

@Component
class FeignLogger(@Value("\${feign.logger.application}") private val feignLoggerApplication: String) : Logger() {
  private val logger = LoggerFactory.getLogger(this.javaClass)

  private val excludedClientsToLog = listOf<String>()

  override fun log(configKey: String?, format: String?, vararg args: Any?) {
  }

  override fun logAndRebufferResponse(configKey: String?, logLevel: Level?, response: Response?, elapsedTime: Long): Response {
    val responseClient = super.logAndRebufferResponse(configKey, logLevel, response, elapsedTime)
    val requestClient = responseClient.request()
    val clientName = configKey!!.split("#").firstOrNull().toString()

    if (excludedClientsToLog.contains(clientName).not()) {
      val request = requestClient.requestTemplate().body()?.let { convertBodyRequest(it) }
      val responseBody = responseClient.body()?.let { convertBodyResponse(it) }
      logger.info(
        "--$feignLoggerApplication --FeignLogger --httpMethod: [{${requestClient.httpMethod().name}}] --url [{${requestClient.url()}}]" +
          " --request [{$request}] --response [{$responseBody}] --responseStatus [{${responseClient.status()}}]"
      )
    }
    return responseClient
  }

  private fun convertBodyRequest(body: ByteArray) = StreamUtils.reader().readContent(ByteArrayInputStream(body))

  private fun convertBodyResponse(body: Response.Body) = String(IOUtils.toByteArray(body.asInputStream()))
}
