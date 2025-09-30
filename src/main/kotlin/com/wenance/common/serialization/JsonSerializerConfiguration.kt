package com.wenance.common.serialization

import com.fasterxml.jackson.databind.ObjectMapper
import javax.annotation.PostConstruct
import org.springframework.context.annotation.Configuration

@Configuration
open class JsonSerializerConfiguration(private val mapper: ObjectMapper) {

  @PostConstruct
  fun postConstruct() {
    JsonUtils.setJsonSerializer(JacksonJsonSerializer(mapper))
  }
}
