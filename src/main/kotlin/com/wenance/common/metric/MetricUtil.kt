package com.wenance.common.metric

import io.micrometer.core.instrument.MeterRegistry

object MetricUtil {
  private lateinit var meterRegistry: MeterRegistry

  fun setMeterRegistry(meterRegistry: MeterRegistry) {
    MetricUtil.meterRegistry = meterRegistry
  }

  fun increment(key: String) {
    meterRegistry.counter(key).increment()
  }
}
