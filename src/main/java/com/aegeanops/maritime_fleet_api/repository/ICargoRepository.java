package com.aegeanops.maritime_fleet_api.repository;

import com.aegeanops.maritime_fleet_api.entity.Cargo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ICargoRepository extends JpaRepository<Cargo, Long> {
    List<Cargo> findByVoyageId(Long voyageId);
    boolean existsByTrackingNumber(String trackingNumber);
}