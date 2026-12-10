package com.koda.tiket.models;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record Ticket(
    @Positive(message = "ID must be greater than 0") long id,
    @NotBlank(message = "Name must be present") String eventName,
    @NotNull(message = "Price must be present") @DecimalMin(value = "0.0", inclusive = false, message = "Price <= 0s") BigDecimal price,
    @Min(value = 0, message = "Stock must be greater than 0") int stock) {
}
