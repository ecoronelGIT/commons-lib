package com.wenance.common.api.filter

import com.wenance.common.api.servlet.ContextManager
import com.wenance.common.api.servlet.HttpServletUtils
import com.wenance.common.api.servlet.request.CachedBodyHttpServletRequest
import com.wenance.common.api.servlet.response.HttpResponseWrapper
import com.wenance.common.metric.MetricLogger
import java.io.IOException
import javax.servlet.Filter
import javax.servlet.FilterChain
import javax.servlet.FilterConfig
import javax.servlet.ServletException
import javax.servlet.ServletRequest
import javax.servlet.ServletResponse
import javax.servlet.http.HttpServletRequest
import javax.servlet.http.HttpServletResponse
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.core.annotation.Order
import org.springframework.stereotype.Component

@Component
@Order(1)
class TransactionMetricFilter(
  private val contextManager: ContextManager,
  private val httpServletUtils: HttpServletUtils,
  private val metricLogger: MetricLogger,
  @Value("\${spring.application.name}") private val applicationName: String
) : Filter {

  private val ignorePaths = listOf(
    "/prometheus",
    "/health",
    "/swagger-ui.html",
    "/swagger-ui",
    "/swagger-resources",
    "/api-docs",
    "/springfox-swagger-ui",
    "/upload",
    "/csrf",
    "/async-logger"
  )

  private val logger = LoggerFactory.getLogger(javaClass)

  @Throws(ServletException::class)
  override fun init(filterConfig: FilterConfig?) { }

  @Throws(IOException::class, ServletException::class)
  override fun doFilter(
    servletRequest: ServletRequest,
    servletResponse: ServletResponse,
    filterChain: FilterChain
  ) {

    val request = getRequest(servletRequest as HttpServletRequest)
    val response = getResponse(servletRequest, servletResponse as HttpServletResponse)
    try {
      contextManager.initContext()
      logRequestInfo(request)
      filterChain.doFilter(request, response)
      logResponseInfo(request, response)
    } catch (unhandledException: Exception) {
      logger.error("--common-ms --ExceptionHandler:exception --message: [{${unhandledException.message}}]")
      logResponseInfo(request, response)
    } finally {
      contextManager.cleanContext()
    }
  }

  private fun logRequestInfo(request: HttpServletRequest) {
    if (!isUrlFiltered(request)) {
      logger.info(httpServletUtils.getLogRequest(request as CachedBodyHttpServletRequest))
    }
  }

  private fun logResponseInfo(request: HttpServletRequest, response: HttpServletResponse) {
    if (!isUrlFiltered(request)) {
      metricLogger.sendMetric(getApplicationName(request.requestURI), mapOf("request_uri" to "${request.method} ${request.requestURI}"))
      metricLogger.sendMetric(getApplicationName(request.requestURI), mapOf("response_status" to "${response.status}"))
      logger.info(
        "${httpServletUtils.getLogRequest(request as CachedBodyHttpServletRequest)} => ${httpServletUtils.getLogResponse(request.requestURL, response as HttpResponseWrapper)}"
      )
    }
  }

  private fun getApplicationName(uri: String) = if (uri.contains("/async-logger")) "${applicationName}_async" else applicationName

  private fun isUrlFiltered(request: HttpServletRequest) = ignorePaths.find { path -> request.requestURL.contains(path) } != null

  private fun getRequest(request: HttpServletRequest) =
    if (isUrlFiltered(request)) request else CachedBodyHttpServletRequest(httpServletUtils.castHttpServletClass(request))

  private fun getResponse(request: HttpServletRequest, response: HttpServletResponse) =
    if (isUrlFiltered(request)) response else HttpResponseWrapper(httpServletUtils.castHttpServletClass(response))

  override fun destroy() {}
}
