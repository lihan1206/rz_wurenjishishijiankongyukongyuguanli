package com.ruanzhu.uavmonitor.service;

import com.ruanzhu.uavmonitor.domain.RealtimePosition;
import com.ruanzhu.uavmonitor.repository.RealtimePositionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class RealtimePositionService {

    private final RealtimePositionRepository realtimePositionRepository;

    public RealtimePositionService(RealtimePositionRepository realtimePositionRepository) {
        this.realtimePositionRepository = realtimePositionRepository;
    }

    public List<RealtimePosition> listLatestByDrone() {
        List<RealtimePosition> positions = realtimePositionRepository.findTop200ByOrderByTimestampDesc();
        Map<String, RealtimePosition> latest = new LinkedHashMap<>();
        for (RealtimePosition position : positions) {
            latest.putIfAbsent(position.getDroneId(), position);
        }
        return new ArrayList<>(latest.values());
    }

    public List<RealtimePosition> listHistory(String droneId) {
        return realtimePositionRepository.findTop20ByDroneIdOrderByTimestampDesc(droneId);
    }

    public RealtimePosition create(RealtimePosition position) {
        position.setId(null);
        return realtimePositionRepository.save(position);
    }
}

