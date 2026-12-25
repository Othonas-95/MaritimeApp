package com.aegeanops.maritime_fleet_api.dto;

import com.aegeanops.maritime_fleet_api.entity.Cargo;
import com.aegeanops.maritime_fleet_api.entity.enums.CargoType;

import java.math.BigDecimal;

public record CargoResponseDTO(
        Long id,
        Long voyageId,
        String voyageCode,
        String trackingNumber,
        String description,
        BigDecimal weightTons,
        CargoType cargoType
) {
    public static CargoResponseDTO from(Cargo cargo) {
        return new CargoResponseDTO(
                cargo.getId(),
                cargo.getVoyage().getId(),
                cargo.getVoyage().getVoyageCode(),
                cargo.getTrackingNumber(),
                cargo.getDescription(),
                cargo.getWeightTons(),
                cargo.getCargoType()

        );
    }
}