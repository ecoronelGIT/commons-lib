package com.wenance.common.api.servlet

import com.wenance.common.metric.MetricLogger
import java.util.UUID
import org.slf4j.MDC
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Component

@Component
class ContextManager(
  @param:Value("\${build.version:local-develop}") private val buildVersion: String,
  private val metricLogger: MetricLogger,
  @Value("\${spring.application.name}") private val applicationName: String
) {

  fun initContext() {
    cleanContext()
    metricLogger.sendMetric(applicationName, mapOf("app_version" to "$buildVersion"))

    val transactionId = UUID.randomUUID().toString()
    MDC.put("TID", transactionId)
    metricLogger.sendMetric(applicationName, mapOf("transaction_id" to transactionId))
  }

  fun cleanContext() {
    MDC.clear()
  }
}
