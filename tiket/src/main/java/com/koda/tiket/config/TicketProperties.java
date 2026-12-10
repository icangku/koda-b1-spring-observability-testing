package com.koda.tiket.config;

import java.math.BigDecimal;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Validated
@ConfigurationProperties(prefix = "store.ticket")
public record TicketProperties(
        @NotNull @DecimalMin("0.01") BigDecimal minPrice,
        @Min(10) @Max(100) int maxPageSize) {

}
