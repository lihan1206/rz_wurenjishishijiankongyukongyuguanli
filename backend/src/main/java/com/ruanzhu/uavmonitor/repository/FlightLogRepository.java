package com.ruanzhu.uavmonitor.repository;

import com.ruanzhu.uavmonitor.domain.FlightLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightLogRepository extends JpaRepository<FlightLog, Long> {
    List<FlightLog> findTop20ByOrderByStartTimeDesc();
}

