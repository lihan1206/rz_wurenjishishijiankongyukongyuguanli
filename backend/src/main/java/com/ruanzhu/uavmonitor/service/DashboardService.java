package com.ruanzhu.uavmonitor.service;

import com.ruanzhu.uavmonitor.domain.Airspace;
import com.ruanzhu.uavmonitor.domain.AirspaceType;
import com.ruanzhu.uavmonitor.domain.RealtimePosition;
import com.ruanzhu.uavmonitor.repository.AirspaceRepository;
import com.ruanzhu.uavmonitor.repository.DroneRepository;
import com.ruanzhu.uavmonitor.repository.FlightLogRepository;
import com.ruanzhu.uavmonitor.repository.RealtimePositionRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final DroneRepository droneRepository;
    private final AirspaceRepository airspaceRepository;
    private final FlightLogRepository flightLogRepository;
    private final RealtimePositionRepository realtimePositionRepository;

    public DashboardService(DroneRepository droneRepository,
                            AirspaceRepository airspaceRepository,
                            FlightLogRepository flightLogRepository,
                            RealtimePositionRepository realtimePositionRepository) {
        this.droneRepository = droneRepository;
        this.airspaceRepository = airspaceRepository;
        this.flightLogRepository = flightLogRepository;
        this.realtimePositionRepository = realtimePositionRepository;
    }

    public DashboardSummary getSummary() {
        List<Airspace> airspaces = airspaceRepository.findAll();
        List<RealtimePosition> latestPositions = latestPositionsByDrone();
        List<WarningItem> warnings = new ArrayList<>();

        for (RealtimePosition position : latestPositions) {
            for (Airspace airspace : airspaces) {
                if (matches(position, airspace)) {
                    warnings.add(new WarningItem(
                            position.getDroneId(),
                            airspace.getName(),
                            airspace.getType().name(),
                            position.getLatitude(),
                            position.getLongitude(),
                            position.getTimestamp(),
                            buildWarningMessage(airspace.getType(), airspace.getName())
                    ));
                }
            }
        }

        warnings.sort(Comparator.comparing(WarningItem::timestamp).reversed());
        return new DashboardSummary(
                droneRepository.count(),
                airspaceRepository.count(),
                flightLogRepository.count(),
                realtimePositionRepository.count(),
                warnings.size(),
                warnings
        );
    }

    private boolean matches(RealtimePosition position, Airspace airspace) {
        if (airspace.getType() == AirspaceType.ALLOWED) {
            return false;
        }
        List<double[]> polygon = PolygonUtils.parsePolygon(airspace.getPolygonJson());
        return PolygonUtils.containsPoint(position.getLongitude(), position.getLatitude(), polygon);
    }

    private String buildWarningMessage(AirspaceType type, String areaName) {
        return switch (type) {
            case FORBIDDEN -> "\u65e0\u4eba\u673a\u5df2\u8fdb\u5165\u7981\u98de\u533a\uff1a" + areaName;
            case LIMITED -> "\u65e0\u4eba\u673a\u5df2\u8fdb\u5165\u9650\u98de\u533a\uff1a" + areaName;
            case ALLOWED -> "\u65e0\u4eba\u673a\u4f4d\u4e8e\u53ef\u98de\u533a\uff1a" + areaName;
        };
    }

    private List<RealtimePosition> latestPositionsByDrone() {
        List<RealtimePosition> positions = realtimePositionRepository.findTop200ByOrderByTimestampDesc();
        Map<String, RealtimePosition> latest = new LinkedHashMap<>();
        for (RealtimePosition position : positions) {
            latest.putIfAbsent(position.getDroneId(), position);
        }
        return new ArrayList<>(latest.values());
    }

    public record WarningItem(String droneId, String airspaceName, String airspaceType,
                              Double latitude, Double longitude,
                              java.time.LocalDateTime timestamp, String message) {
    }

    public record DashboardSummary(long droneCount, long airspaceCount, long flightLogCount,
                                   long positionCount, long warningCount,
                                   List<WarningItem> warningItems) {
    }
}
