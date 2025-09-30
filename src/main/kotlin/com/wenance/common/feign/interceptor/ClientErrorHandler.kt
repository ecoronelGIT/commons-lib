package com.wenance.common.feign.interceptor

import feign.Response

interface ClientErrorHandler {

  fun handleError(methodKey: String?, body: String, response: Response): RuntimeException
}
