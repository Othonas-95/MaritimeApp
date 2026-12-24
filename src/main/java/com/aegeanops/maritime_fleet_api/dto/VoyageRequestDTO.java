package com.aegeanops.maritime_fleet_api.dto;

import com.aegeanops.maritime_fleet_api.entity.enums.VoyageStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record VoyageRequestDTO(

        @NotBlank(message = "Voyage code is required")
        String voyageCode,

        @NotNull(message = "Vessel ID is required")
        Long vesselId,

        @NotNull(message = "Origin port ID is required")
        Long originPortId,

        @NotNull(message = "Destination port ID is required")
        Long destinationPortId,

        @NotNull(message = "Departure time is required")
        Instant departureTime,

        @NotNull(message = "Estimated arrival time is required")
        Instant arrivalTime,

        VoyageStatus status
) {}