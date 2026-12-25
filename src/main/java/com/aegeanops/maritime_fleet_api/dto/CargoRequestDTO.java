package com.aegeanops.maritime_fleet_api.dto;

import com.aegeanops.maritime_fleet_api.entity.enums.CargoType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CargoRequestDTO(
        @NotNull(message = "Voyage ID is required")
        Long voyageId,

        @NotBlank(message = "Tracking number is required")
        @Size(max = 50)
        String trackingNumber,

        @NotBlank(message = "Description is required")
        String description,

        @NotNull(message = "Weight is required")
        @Positive(message = "Weight must be positive")
        BigDecimal weightTons,

        @NotNull(message = "Cargo type is required")
        CargoType cargoType

        ) {}