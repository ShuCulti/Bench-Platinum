package com.platinumbench.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record CreateModelFileRequestDto(
    @NotNull @Positive Long modelId,
    @NotBlank String quant,
    @NotNull @Positive Long sizeBytes,
    @NotBlank @Pattern(regexp = "[a-fA-F0-9]{64}") String sha256) {}
