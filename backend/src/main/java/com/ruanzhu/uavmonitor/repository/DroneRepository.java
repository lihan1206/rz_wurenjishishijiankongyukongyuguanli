package com.ruanzhu.uavmonitor.repository;

import com.ruanzhu.uavmonitor.domain.Drone;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DroneRepository extends JpaRepository<Drone, Long> {
    Optional<Drone> findByDroneId(String droneId);

    boolean existsByDroneId(String droneId);
}

