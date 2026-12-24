package com.aegeanops.maritime_fleet_api.repository;

import com.aegeanops.maritime_fleet_api.entity.Voyage;
import com.aegeanops.maritime_fleet_api.entity.enums.VoyageStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IVoyageRepository extends JpaRepository<Voyage, Long> {
    Optional<Voyage> findByVoyageCode(String voyageCode);
    boolean existsByVoyageCode(String voyageCode);
    List<Voyage> findByStatus(VoyageStatus status);
    List<Voyage> findByVesselId(Long vesselId);
}