package com.example.southmartbackend.dto;

import jakarta.validation.constraints.NotBlank;

public record ProductRequest (
    @NotBlank String name,
    @NotBlank String productType,
    String description
) {}