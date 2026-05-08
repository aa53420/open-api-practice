package com.example.open_api_practice.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import org.springdoc.core.customizers.OpenApiCustomizer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.util.AntPathMatcher

@Configuration
class OpenApiConfig {

    private val excludedPaths = listOf(
        "/scalar/**",
    )

    @Bean
    fun openApi(): OpenAPI = OpenAPI()
        .info(
            Info()
                .title("Open API Practice")
                .description("Swagger UI · Scalar · Redoc 연동 연습 프로젝트")
                .version("v1.0.0")
        )

    @Bean
    fun pathExclusionCustomizer(): OpenApiCustomizer {
        val matcher = AntPathMatcher()
        return OpenApiCustomizer { openApi ->
            openApi.paths?.keys?.removeIf { path ->
                excludedPaths.any { pattern -> matcher.match(pattern, path) }
            }
        }
    }
}
