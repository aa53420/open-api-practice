package com.example.open_api_practice.config

import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer

fun interface OpenApiAccessPolicy {
    fun apply(
        auth: AuthorizeHttpRequestsConfigurer<*>.AuthorizationManagerRequestMatcherRegistry
    )
}
