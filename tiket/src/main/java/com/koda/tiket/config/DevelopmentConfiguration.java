package com.koda.tiket.config;

import org.slf4j.Logger;
import org.springframework.aop.support.AopUtils;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.koda.tiket.services.TicketService;

@Configuration(proxyBeanMethods = false)
@Profile("dev")
public class DevelopmentConfiguration {
  private static final Logger log = org.slf4j.LoggerFactory.getLogger(DevelopmentConfiguration.class);

  @Bean
  public ApplicationRunner developmentStartupLogger(TicketProperties properties) {
    return args -> {
      log.info("Development environment is active");
      log.info("Ticket configuration: minPrice={}, maxPageSize={}", properties.minPrice(), properties.maxPageSize());
    };
  }

  @Bean
  @ConditionalOnProperty(prefix = "store.demo", name = "proxy-enabled", havingValue = "true")
  public ApplicationRunner proxyDemonstraction(TicketService ticketService) {
    return args -> {
      log.info("[DEMO] Is AOP Proxy: {}", AopUtils.isAopProxy(ticketService));
      log.info("[DEMO] Is GLIB Proxy: {}", AopUtils.isCglibProxy(ticketService));

      log.info("[DEMO] Case 1: Direct proxy invocation");
      var directResult = ticketService.findById(1L);
      log.info("[DEMO] Case 1: Ticket found: {}", directResult.isPresent());

      log.info("[DEMO] Case 2: Self-Invocation");
      var selfResult = ticketService.findByIdViaSelfInvocation(1L);
      log.info("[DEMO] Case 2: Product found: {}", selfResult.isPresent());
    };
  }
}
