package com.koda.tiket.config.practice;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.koda.tiket.interfaces.TicketRepository;
import com.koda.tiket.repository.InMemoryTicket;

@Configuration(proxyBeanMethods = false)
@Profile("dev")
public class BeanResolutionDemoConfiguration {
  @Bean // mendaftarkan object repository kedua
  public TicketRepository demoProductRepository() {
    return new InMemoryTicket();
  }
}