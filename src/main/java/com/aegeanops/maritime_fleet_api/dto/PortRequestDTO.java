package com.aegeanops.maritime_fleet_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record PortRequestDTO(
        @NotBlank(message = "UN/LOCODE is required")
        @Pattern(regexp = "^[A-Z]{2}[A-Z0-9]{3}$", message = "UN/LOCODE must be 5 uppercase characters (e.g., GRPIR)")
        String unLocode,

        @NotBlank(message = "Port name is required")
        @Size(max = 150)
        String name,

        @NotBlank(message = "Country is required")
        @Size(max = 100)
        String country
) {}