package com.aegeanops.maritime_fleet_api.dto;

import com.aegeanops.maritime_fleet_api.entity.enums.VesselStatus;
import com.aegeanops.maritime_fleet_api.entity.enums.VesselType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record VesselRequestDTO(
        @NotBlank(message = "IMO number is required")
        @Pattern(regexp = "\\d{7}", message = "IMO number must be exactly 7 digits")
        String imoNumber,

        @NotBlank(message = "Vessel name is required")
        @Size(max = 150)
        String name,

        @NotNull(message = "Vessel type is required")
        VesselType vesselType,

        @NotNull(message = "DWT capacity is required")
        @DecimalMin(value = "0.01", message = "DWT capacity must be positive")
        BigDecimal dwtCapacity,

        @NotNull(message = "Vessel status is required")
        VesselStatus status) {
}
