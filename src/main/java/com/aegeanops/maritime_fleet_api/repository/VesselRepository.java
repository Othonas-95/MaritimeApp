package com.aegeanops.maritime_fleet_api.repository;

import com.aegeanops.maritime_fleet_api.entity.Vessel;
import org.springframework.data.jpa.repository.JpaRepository;
import com.aegeanops.maritime_fleet_api.entity.enums.VesselStatus;

import java.util.List;
import java.util.Optional;

public interface VesselRepository {extends JpaRepository<Vessel, Long>
    {
        Optional<Vessel> findByImoNumber (String imoNumber);
        boolean existsByImoNumber (String imoNumber);
        List<Vessel> findByStatus (VesselStatus status);
    }
}
