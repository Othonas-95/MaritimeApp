package com.aegeanops.maritime_fleet_api.dto;

import com.aegeanops.maritime_fleet_api.entity.Vessel;
import com.aegeanops.maritime_fleet_api.entity.enums.VesselStatus;
import com.aegeanops.maritime_fleet_api.entity.enums.VesselType;

import java.math.BigDecimal;

public record VesselResponse(
        Long id,
        String imoNumber,
        String name,
        VesselType vesselType,
        BigDecimal dwtCapacity,
        VesselStatus status
) {
    public static VesselResponse from(Vessel vessel) {
        return new VesselResponse(
                vessel.getId(),
                vessel.getImoNumber(),
                vessel.getName(),
                vessel.getVesselType(),
                vessel.getDwtCapacity(),
                vessel.getStatus()
        );
    }
}