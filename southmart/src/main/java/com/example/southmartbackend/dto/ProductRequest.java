package com.example.southmartbackend.dto;

import com.example.southmartbackend.model.ProductType;
import jakarta.validation.constraints.NotBlank;

public record ProductRequest (
    @NotBlank String name,
    @NotBlank ProductType productType,
    String description
) {}