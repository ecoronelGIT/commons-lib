package com.wenance.common.metric.test

import com.wenance.common.metric.MetricLogger
import com.wenance.common.serialization.JsonUtils
import org.slf4j.LoggerFactory
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component

@Profile("test")
@Component
class MockMetricLoggerComponent : MetricLogger {
  private val logger = LoggerFactory.getLogger(this.javaClass)

  override fun sendMetric(serviceName: String, attributes: Map<String, Any>) {
    logger.info("MockMetricLoggerComponent:sendMetric serviceName:$serviceName, attributes:${JsonUtils.toString(attributes)}")
  }
}
