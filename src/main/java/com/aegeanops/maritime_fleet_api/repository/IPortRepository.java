package com.aegeanops.maritime_fleet_api.repository;

import com.aegeanops.maritime_fleet_api.entity.Port;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IPortRepository extends JpaRepository<Port, Long> {
    Optional<Port> findByUnLocode(String unLocode);
    boolean existsByUnLocode(String unLocode);
}