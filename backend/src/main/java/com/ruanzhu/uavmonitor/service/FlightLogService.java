package com.ruanzhu.uavmonitor.service;

import com.ruanzhu.uavmonitor.common.NotFoundException;
import com.ruanzhu.uavmonitor.domain.FlightLog;
import com.ruanzhu.uavmonitor.repository.FlightLogRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Service
public class FlightLogService {

    private final FlightLogRepository flightLogRepository;

    public FlightLogService(FlightLogRepository flightLogRepository) {
        this.flightLogRepository = flightLogRepository;
    }

    public List<FlightLog> listLatest() {
        return flightLogRepository.findTop20ByOrderByStartTimeDesc();
    }

    public FlightLog create(FlightLog flightLog) {
        flightLog.setId(null);
        if (flightLog.getStartTime() != null && flightLog.getEndTime() != null && flightLog.getDuration() == null) {
            flightLog.setDuration((int) Duration.between(flightLog.getStartTime(), flightLog.getEndTime()).getSeconds());
        }
        return flightLogRepository.save(flightLog);
    }

    public void delete(Long id) {
        FlightLog current = flightLogRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("\u672a\u627e\u5230\u5bf9\u5e94\u98de\u884c\u8bb0\u5f55"));
        flightLogRepository.delete(current);
    }
}
