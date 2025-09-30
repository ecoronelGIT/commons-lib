package com.wenance.common.feign.interceptor

import feign.RequestInterceptor
import feign.RequestTemplate
import org.springframework.stereotype.Component

@Component
class FeignClientRequestInterceptor : RequestInterceptor {
  override fun apply(requestTemplate: RequestTemplate) { }
}
