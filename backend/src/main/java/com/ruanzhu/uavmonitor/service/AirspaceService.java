package com.ruanzhu.uavmonitor.service;

import com.ruanzhu.uavmonitor.common.NotFoundException;
import com.ruanzhu.uavmonitor.domain.Airspace;
import com.ruanzhu.uavmonitor.repository.AirspaceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AirspaceService {

    private final AirspaceRepository airspaceRepository;

    public AirspaceService(AirspaceRepository airspaceRepository) {
        this.airspaceRepository = airspaceRepository;
    }

    public List<Airspace> listAll() {
        return airspaceRepository.findAll();
    }

    public Airspace get(Long id) {
        return airspaceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("\u672a\u627e\u5230\u5bf9\u5e94\u7a7a\u57df"));
    }

    public Airspace create(Airspace airspace) {
        airspace.setId(null);
        return airspaceRepository.save(airspace);
    }

    public Airspace update(Long id, Airspace incoming) {
        Airspace current = get(id);
        current.setName(incoming.getName());
        current.setType(incoming.getType());
        current.setPolygonJson(incoming.getPolygonJson());
        current.setDescription(incoming.getDescription());
        return airspaceRepository.save(current);
    }

    public void delete(Long id) {
        Airspace current = get(id);
        airspaceRepository.delete(current);
    }
}
