package com.wenance.common.metric.request

data class MetricRequest(
  val topic: String,
  val payload: BodyPayload,
  val timestamp: Long = System.currentTimeMillis()
)

data class BodyPayload(
  val body: MutableMap<String, Any>
)
