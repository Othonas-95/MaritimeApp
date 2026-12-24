package com.aegeanops.maritime_fleet_api.repository;

import com.aegeanops.maritime_fleet_api.entity.Vessel;
import com.aegeanops.maritime_fleet_api.entity.enums.VesselStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IVesselRepository extends JpaRepository<Vessel, Long>
    {
        Optional<Vessel> findByImoNumber (String imoNumber);
        boolean existsByImoNumber (String imoNumber);
        List<Vessel> findByStatus (VesselStatus status);
    }