package com.ruanzhu.uavmonitor.controller;

import com.ruanzhu.uavmonitor.common.ApiResponse;
import com.ruanzhu.uavmonitor.domain.Airspace;
import com.ruanzhu.uavmonitor.service.AirspaceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/airspaces")
public class AirspaceController {

    private final AirspaceService airspaceService;

    public AirspaceController(AirspaceService airspaceService) {
        this.airspaceService = airspaceService;
    }

    @GetMapping
    public ApiResponse<List<Airspace>> list() {
        return ApiResponse.ok("查询空域列表成功", airspaceService.listAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Airspace> get(@PathVariable Long id) {
        return ApiResponse.ok("查询空域成功", airspaceService.get(id));
    }

    @PostMapping
    public ApiResponse<Airspace> create(@Valid @RequestBody Airspace airspace) {
        return ApiResponse.ok("空域新增成功", airspaceService.create(airspace));
    }

    @PutMapping("/{id}")
    public ApiResponse<Airspace> update(@PathVariable Long id, @Valid @RequestBody Airspace airspace) {
        return ApiResponse.ok("空域更新成功", airspaceService.update(id, airspace));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        airspaceService.delete(id);
        return ApiResponse.ok("空域删除成功", null);
    }
}

