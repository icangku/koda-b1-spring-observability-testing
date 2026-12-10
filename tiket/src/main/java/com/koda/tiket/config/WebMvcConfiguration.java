package com.koda.tiket.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.koda.tiket.common.filter.CorrelationIdFilter;
import com.koda.tiket.common.interceptor.HandlerLoggingInterceptor;

import lombok.RequiredArgsConstructor;

@Configuration(proxyBeanMethods = false)
@RequiredArgsConstructor
public class WebMvcConfiguration implements WebMvcConfigurer {
  private final HandlerLoggingInterceptor interceptor;
  private final CorsProperties corsProperties;

  @Override
  public void addInterceptors(InterceptorRegistry registry) {
    registry.addInterceptor(interceptor).addPathPatterns("/api/v1/*").order(0);
  }

  @Override
  public void addCorsMappings(CorsRegistry registry) {
    String[] allowedOrigins = corsProperties.allowedOrigins().toArray(String[]::new);

    registry.addMapping("/api/v1/**")
        .allowedOrigins(allowedOrigins)
        .allowedMethods("GET", "HEAD", "POST", "PUT", "DELETE", "PATCH")
        .allowedHeaders(HttpHeaders.ACCEPT, HttpHeaders.CONTENT_TYPE)
        .exposedHeaders(
            HttpHeaders.CONTENT_DISPOSITION,
            HttpHeaders.LOCATION,
            CorrelationIdFilter.HEADER_NAME)
        .allowCredentials(true)
        .maxAge(600);
  }
}
