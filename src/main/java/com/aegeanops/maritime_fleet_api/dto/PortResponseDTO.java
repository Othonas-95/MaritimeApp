package com.aegeanops.maritime_fleet_api.dto;

import com.aegeanops.maritime_fleet_api.entity.Port;

public record PortResponseDTO( Long id,String unLocode, String name, String country ) {
    public static PortResponseDTO from(Port port) {
        return new PortResponseDTO(
                port.getId(),
                port.getUnLocode(),
                port.getName(),
                port.getCountry()
        );
    }
}
