package com.ruanzhu.uavmonitor.repository;

import com.ruanzhu.uavmonitor.domain.Airspace;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AirspaceRepository extends JpaRepository<Airspace, Long> {
}

