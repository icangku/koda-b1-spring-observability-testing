package com.koda.tiket.storage.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Validated
@ConfigurationProperties(prefix = "store.storage")
public record FileStorageProperties(@NotBlank String rootDirectory,
                @Positive long maxFileSizeBytes) {

}
