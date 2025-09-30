package com.wenance.common.feign.configuration

import com.wenance.common.feign.interceptor.ClientErrorHandler
import com.wenance.common.feign.interceptor.FeignClientRequestInterceptor
import com.wenance.common.feign.interceptor.FeignErrorDecoder
import feign.Logger
import feign.Retryer
import feign.codec.Encoder
import feign.form.spring.SpringFormEncoder
import java.util.concurrent.TimeUnit
import org.springframework.beans.factory.ObjectFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.http.HttpMessageConverters
import org.springframework.cloud.openfeign.support.SpringEncoder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
open class FeignConfiguration(
  @Value("\${feign.logger.application}") private val feignLoggerApplication: String,
  private val clientErrorHandler: ClientErrorHandler
) {

  @Bean
  open fun feignLoggerLevel(): Logger.Level? {
    return Logger.Level.FULL
  }

  @Bean
  open fun retry(): Retryer {
    return Retryer.Default(TimeUnit.SECONDS.toMillis(1), TimeUnit.SECONDS.toMillis(2), 3)
  }

  @Bean
  open fun errorDecoder(): FeignErrorDecoder {
    return FeignErrorDecoder(feignLoggerApplication, clientErrorHandler)
  }

  @Bean
  open fun feignFormEncoder(converters: ObjectFactory<HttpMessageConverters>): Encoder {
    return SpringFormEncoder(SpringEncoder(converters))
  }

  @Bean
  open fun feignRequestInterceptor(): FeignClientRequestInterceptor {
    return FeignClientRequestInterceptor()
  }
}
