package com.ruanzhu.uavmonitor.repository;

import com.ruanzhu.uavmonitor.domain.RealtimePosition;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RealtimePositionRepository extends JpaRepository<RealtimePosition, Long> {
    List<RealtimePosition> findTop200ByOrderByTimestampDesc();

    List<RealtimePosition> findTop20ByDroneIdOrderByTimestampDesc(String droneId);
}

