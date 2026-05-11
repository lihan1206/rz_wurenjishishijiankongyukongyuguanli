package com.ruanzhu.uavmonitor.service;

import com.ruanzhu.uavmonitor.common.NotFoundException;
import com.ruanzhu.uavmonitor.domain.Drone;
import com.ruanzhu.uavmonitor.repository.DroneRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DroneService {

    private final DroneRepository droneRepository;

    public DroneService(DroneRepository droneRepository) {
        this.droneRepository = droneRepository;
    }

    public List<Drone> listAll() {
        return droneRepository.findAll();
    }

    public Drone get(Long id) {
        return droneRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("未找到对应无人机"));
    }

    public Drone create(Drone drone) {
        drone.setId(null);
        return droneRepository.save(drone);
    }

    public Drone update(Long id, Drone incoming) {
        Drone current = get(id);
        current.setDroneId(incoming.getDroneId());
        current.setModel(incoming.getModel());
        current.setOwnerName(incoming.getOwnerName());
        current.setOwnerContact(incoming.getOwnerContact());
        current.setStatus(incoming.getStatus());
        return droneRepository.save(current);
    }

    public void delete(Long id) {
        Drone current = get(id);
        droneRepository.delete(current);
    }
}

