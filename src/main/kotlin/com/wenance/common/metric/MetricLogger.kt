package com.wenance.common.metric

interface MetricLogger {

  fun sendMetric(serviceName: String, attributes: Map<String, Any>)
}
