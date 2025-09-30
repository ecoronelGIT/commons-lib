package com.wenance.common.api.swagger

import io.swagger.v3.oas.models.Components
import io.swagger.v3.oas.models.ExternalDocumentation
import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.info.License
import io.swagger.v3.oas.models.security.OAuthFlow
import io.swagger.v3.oas.models.security.OAuthFlows
import io.swagger.v3.oas.models.security.Scopes
import io.swagger.v3.oas.models.security.SecurityScheme
import org.springdoc.core.GroupedOpenApi
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
open class SwaggerConfig(
  @Value("\${build.version:local-develop}") private val buildVersion: String,
  @Value("\${swagger.controller.package}") private val controllersPackage: String,
  @Value("\${swagger.title}") private val title: String,
  @Value("\${swagger.description}") private val description: String,
  @Value("\${connector.authorization.base_url}") private val authenticationUrl: String,
) {

  @Bean
  open fun publicApi(): GroupedOpenApi? {
    return GroupedOpenApi.builder()
      .group("public")
      .packagesToScan(controllersPackage)
      .build()
  }

  @Bean
  open fun springOpenAPI(): OpenAPI? {
    return OpenAPI()
      .info(
        Info().title(title)
          .description(description)
          .version(buildVersion)
          .license(License().name("Apache 2.0").url("http://springdoc.org"))
      )
      .externalDocs(
        ExternalDocumentation()
          .description("SpringShop Wiki Documentation")
          .url("https://springshop.wiki.github.org/docs")
      )
      .components(
        Components().addSecuritySchemes(
          "oauth2",
          securityScheme()
        )
      )
  }

  private fun securityScheme(): SecurityScheme {
    return SecurityScheme()
      .type(SecurityScheme.Type.OAUTH2)
      .flows(
        OAuthFlows()
          .password(
            OAuthFlow()
              .tokenUrl("$authenticationUrl/oauth/token")
              .scopes(Scopes())
          )
      )
  }
}
