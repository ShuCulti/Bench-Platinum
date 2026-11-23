package com.platinumbench.controller.dto;

import jakarta.validation.constraints.NotBlank;

public record CreatePromptRequestDto(
    @NotBlank String promptText,
    String expectedAnswer) {}
