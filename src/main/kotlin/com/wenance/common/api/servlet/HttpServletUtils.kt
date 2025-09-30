package com.wenance.common.api.servlet

import com.wenance.common.api.servlet.request.CachedBodyHttpServletRequest
import com.wenance.common.api.servlet.response.HttpResponseWrapper
import com.wenance.common.serialization.JsonUtils
import com.wenance.common.stream.StreamUtils
import java.util.Collections
import java.util.function.Function
import javax.servlet.ServletRequest
import javax.servlet.ServletResponse
import javax.servlet.http.HttpServletRequest
import javax.servlet.http.HttpServletResponse
import org.springframework.stereotype.Component

@Component
class HttpServletUtils {
  private val ignoreQueryProperties = listOf("password", "profile_image", "token")
  private val ignoreBodyUrl = listOf("/upload", "/password", "/check_token")
  private val blurResponse = listOf("/token")

  fun castHttpServletClass(request: ServletRequest) = request as HttpServletRequest
  fun castHttpServletClass(response: ServletResponse) = response as HttpServletResponse

  private fun logObject(body: Any): String {
    return try {
      JsonUtils.toString(body)
    } catch (e: Exception) {
      "ParseError"
    }
  }

  fun getLogRequest(request: CachedBodyHttpServletRequest) =
    "Request=" + logObject(
      mapOf(
        "remote" to request.remoteAddr,
        "method" to request.method,
        "url" to request.requestURL,
        "query" to getQueryString(request),
        "headers" to getHeadersOf(request),
        "body" to getBodyString(request)
      )
    )

  fun getLogResponse(url: StringBuffer, response: HttpResponseWrapper) =
    "Response=" + logObject(
      mapOf(
        "status" to response.status,
        "committed" to response.isCommitted,
        "headers" to getHeadersOf(response),
        "body" to getResponse(url, response.getContent())
      )
    )

  private fun getResponse(url: StringBuffer, response: String): String {
    if (blurResponse.find { path -> url.contains(path) } == null) {
      return response
    }
    return "Response blurred"
  }

  private fun getBodyString(request: CachedBodyHttpServletRequest): String {
    if (ignoreBodyUrl.find { path -> request.requestURL.contains(path) } == null) {
      val body = StreamUtils.reader().readContent(request.inputStream)
      val index = body.indexOf(PASSWORD)
      return if (index != -1) {
        val possibleEndIndex = body.indexOf(PASSWORD) + PASSWORD_JSON_LENGTH
        val endIndex = if (possibleEndIndex > body.length) body.length else possibleEndIndex
        body.substring(body.indexOf(PASSWORD), endIndex)
      } else body
    }
    return ""
  }

  private fun getQueryString(request: HttpServletRequest): String {
    val queryString = StringBuffer()
    request.parameterMap?.let { it.forEach { (key, value) -> queryString.append(getValue(key, value)) } }
    request.queryString?.let { queryString.append(getQueryStringValue(it)) }
    return queryString.toString()
  }

  private fun getValue(key: String, value: Array<String>): String {
    if (!ignoreQueryProperties.contains(key.lowercase())) {
      var data = "$key="
      if (value.isNotEmpty()) data += value[0]
      return "$data&"
    }
    return ""
  }

  private fun getQueryStringValue(value: String) =
    if (ignoreQueryProperties.find { key -> value.contains("$key=") } == null) value else ""

  private fun getHeadersOf(request: HttpServletRequest) =
    getHeaders(
      Collections.list(request.headerNames),
      Function { name: String? -> Collections.list(request.getHeaders(name)) }
    )

  private fun getHeadersOf(response: HttpServletResponse) =
    getHeaders(response.headerNames, Function { name: String? -> response.getHeaders(name) })

  private fun getHeaders(
    headersNames: Collection<String>,
    headerValuesResolver: Function<String, Collection<String>>
  ): List<Map<String, String>> {
    return headersNames
      .map { name: String ->
        headerValuesResolver.apply(name)
          .map { value: String -> name to value }
      }
      .flatten()
      .map { header: Pair<String, String> ->
        mapOf("name" to header.first, "value" to header.second)
      }
  }

  companion object {
    const val PASSWORD_JSON_LENGTH = 23
    const val PASSWORD = "password"
  }
}
