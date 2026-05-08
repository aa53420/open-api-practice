package com.example.open_api_practice.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile

@Configuration
class OpenApiAccessConfig {
    private val paths = arrayOf(
        "/v3/api-docs/**",
        "/swagger-ui/**", "/swagger-ui.html",
        "/scalar/**",
        "/redoc.html", "/webjars/**",
    )

    /** prod: Swagger · Scalar · Redoc 완전 차단 */
    @Bean("openApiAccessPolicy")
    @Profile("prod")
    fun prod(): OpenApiAccessPolicy = OpenApiAccessPolicy { auth ->
        auth.requestMatchers(*paths).denyAll()
    }

    /** !prod: 인증된 사용자만 허용 */
    @Bean("openApiAccessPolicy")
    @Profile("!prod")
    fun nonProd(): OpenApiAccessPolicy = OpenApiAccessPolicy { auth ->
        auth.requestMatchers(*paths).authenticated()
    }

//    @Bean("openApiAccessPolicy")
//    @Profile("prod")
//    fun prod(): OpenApiAccessPolicy = object : OpenApiAccessPolicy {
//        override fun apply(
//            auth: AuthorizeHttpRequestsConfigurer<*>.AuthorizationManagerRequestMatcherRegistry
//        ) {
//            auth.requestMatchers(*paths).denyAll()
//        }
//    }
//
//    @Bean("openApiAccessPolicy")
//    @Profile("!prod")
//    fun nonProd(): OpenApiAccessPolicy = object : OpenApiAccessPolicy {
//        override fun apply(
//            auth: AuthorizeHttpRequestsConfigurer<*>.AuthorizationManagerRequestMatcherRegistry
//        ) {
//            auth.requestMatchers(*paths).authenticated()
//        }
//    }
}