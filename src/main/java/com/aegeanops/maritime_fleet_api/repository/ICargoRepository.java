package com.aegeanops.maritime_fleet_api.repository;

import com.aegeanops.maritime_fleet_api.entity.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ICargoRepository extends JpaRepository<Cargo, Long> {
    Optional<Cargo> findByTrackingNumber(String trackingNumber);
    List<Cargo> findByVoyageId(Long voyageId);
}