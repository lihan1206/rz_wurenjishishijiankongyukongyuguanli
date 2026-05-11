package com.ruanzhu.uavmonitor.controller;

import com.ruanzhu.uavmonitor.common.ApiResponse;
import com.ruanzhu.uavmonitor.domain.Drone;
import com.ruanzhu.uavmonitor.service.DroneService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drones")
public class DroneController {

    private final DroneService droneService;

    public DroneController(DroneService droneService) {
        this.droneService = droneService;
    }

    @GetMapping
    public ApiResponse<List<Drone>> list() {
        return ApiResponse.ok("\u67e5\u8be2\u65e0\u4eba\u673a\u5217\u8868\u6210\u529f", droneService.listAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Drone> get(@PathVariable Long id) {
        return ApiResponse.ok("\u67e5\u8be2\u65e0\u4eba\u673a\u6210\u529f", droneService.get(id));
    }

    @PostMapping
    public ApiResponse<Drone> create(@Valid @RequestBody Drone drone) {
        return ApiResponse.ok("\u65e0\u4eba\u673a\u65b0\u589e\u6210\u529f", droneService.create(drone));
    }

    @PutMapping("/{id}")
    public ApiResponse<Drone> update(@PathVariable Long id, @Valid @RequestBody Drone drone) {
        return ApiResponse.ok("\u65e0\u4eba\u673a\u66f4\u65b0\u6210\u529f", droneService.update(id, drone));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        droneService.delete(id);
        return ApiResponse.ok("\u65e0\u4eba\u673a\u5220\u9664\u6210\u529f", null);
    }
}
