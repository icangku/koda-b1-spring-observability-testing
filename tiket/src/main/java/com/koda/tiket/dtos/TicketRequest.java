package com.koda.tiket.dtos;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record TicketRequest(
    @NotBlank @Size(max = 120) String name,
    @NotNull @DecimalMin(value = "0.0") @Digits(integer = 12, fraction = 2) BigDecimal price,
    @NotNull @PositiveOrZero @Max(value = 1_000_000) int stock) {
}
