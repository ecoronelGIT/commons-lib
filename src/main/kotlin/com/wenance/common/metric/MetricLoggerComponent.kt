package com.wenance.common.metric

import com.wenance.common.metric.constant.Headers
import com.wenance.common.metric.request.BodyPayload
import com.wenance.common.metric.request.MetricRequest
import com.wenance.common.serialization.JsonUtils
import kotlinx.coroutines.runBlocking
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Profile
import org.springframework.http.MediaType
import org.springframework.stereotype.Component
import org.springframework.web.reactive.function.client.WebClient
import org.springframework.web.reactive.function.client.awaitExchange

@Component
@Profile("!test")
open class MetricLoggerComponent(
  @Value("\${async.logger.base-url}") private val metricUrl: String,
  @Value("\${async.logger.token}") private val token: String,
  @Value("\${async.logger.topic}") private val topic: String
) : MetricLogger {
  private val logger = LoggerFactory.getLogger(this.javaClass)

  override fun sendMetric(serviceName: String, attributes: Map<String, Any>) = runBlocking {
    try {
      val metricRequest = MetricRequest(
        topic = topic,
        payload = BodyPayload(generatePayload(serviceName, attributes))
      )
      WebClient
        .create()
        .post()
        .uri(metricUrl)
        .header(Headers.PUBLISH_TOKEN, token)
        .contentType(MediaType.APPLICATION_JSON)
        .accept(MediaType.APPLICATION_JSON)
        .bodyValue(JsonUtils.toString(metricRequest))
        .awaitExchange { response ->
          logger.debug(
            "MetricLoggerComponent::sendMetric --MetricRequest:[{$metricRequest]" +
              " --rawStatusCodeResponse: [{${response.rawStatusCode()}}]"
          )
        }
    } catch (ex: Exception) {
      logger.error(
        "MetricLoggerComponent::sendMetric --serviceName:[{$serviceName]" +
          " --attributes: [{$attributes}}] --error:[{${ex.message}}]"
      )
    }
  }

  private fun generatePayload(serviceName: String, attributes: Map<String, Any>): MutableMap<String, Any> {
    val map = mutableMapOf<String, Any>("serviceName" to serviceName)
    map.putAll(attributes)
    return map
  }
}
