package com.wenance.common.metric.configuration

import com.wenance.common.metric.MetricUtil
import io.micrometer.core.instrument.MeterRegistry
import javax.annotation.PostConstruct
import org.springframework.context.annotation.Configuration

@Configuration
open class MetricConfig(private val meterRegistry: MeterRegistry) {

  @PostConstruct
  fun postConstruct() {
    MetricUtil.setMeterRegistry(meterRegistry)
  }
}
