package com.platinumbench.controller.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateRunConfigRequestDto(
    @NotNull @Min(0) Integer ngpuLayers,
    @NotNull @Positive Integer ctxSize,
    @NotNull @Positive Integer batchSize,
    @NotNull Boolean flashAttn,
    @NotNull @Positive Integer threads) {}
