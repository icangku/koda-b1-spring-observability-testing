package com.koda.tiket.config.practice;

import org.springframework.context.annotation.Bean;

// @Configuration(proxyBeanMethods = false)
// @Profile("dev")
public class CircularDependency {
  public record ProductDemo(FileDemo file) {
  }

  public record FileDemo(ProductDemo product) {
  }

  @Bean
  public ProductDemo productDemo(FileDemo fileDemo) {
    return new ProductDemo(fileDemo);
  }

  public FileDemo fileDemo(ProductDemo productDemo) {
    return new FileDemo(productDemo);
  }
}