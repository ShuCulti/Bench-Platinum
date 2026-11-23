package com.platinumbench.controller.dto;

import jakarta.validation.constraints.NotBlank;

public record CreatePromptSetRequestDto(
    @NotBlank String name,
    String description) {}
