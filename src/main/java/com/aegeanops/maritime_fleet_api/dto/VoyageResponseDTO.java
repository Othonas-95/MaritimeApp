package com.aegeanops.maritime_fleet_api.dto;

import com.aegeanops.maritime_fleet_api.entity.Voyage;
import com.aegeanops.maritime_fleet_api.entity.enums.VoyageStatus;

import java.time.Instant;

import com.aegeanops.maritime_fleet_api.entity.Voyage;
import com.aegeanops.maritime_fleet_api.entity.enums.VoyageStatus;

import java.time.Instant;

public record VoyageResponseDTO(
        Long id,
        Long vesselId,
        String vesselName,
        Long originPortId,
        String originPortName,
        Long destinationPortId,
        String destinationPortName,
        Instant departureTime,
        Instant arrivalTime,
        VoyageStatus status,
        String voyageCode
) {
    public static VoyageResponseDTO from(Voyage voyage) {
        return new VoyageResponseDTO(
                voyage.getId(),
                voyage.getVessel().getId(),
                voyage.getVessel().getName(),
                voyage.getOriginPort().getId(),
                voyage.getOriginPort().getName(),
                voyage.getDestinationPort().getId(),
                voyage.getDestinationPort().getName(),
                voyage.getDepartureTime().toInstant(),
                voyage.getEstimatedArrivalTime().toInstant(),
                voyage.getStatus(),
                voyage.getVoyageCode()
        );
    }
}