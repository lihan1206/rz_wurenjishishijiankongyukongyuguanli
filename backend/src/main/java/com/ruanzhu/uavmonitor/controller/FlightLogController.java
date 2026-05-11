package com.ruanzhu.uavmonitor.controller;

import com.ruanzhu.uavmonitor.common.ApiResponse;
import com.ruanzhu.uavmonitor.domain.FlightLog;
import com.ruanzhu.uavmonitor.service.FlightLogService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flight-logs")
public class FlightLogController {

    private final FlightLogService flightLogService;

    public FlightLogController(FlightLogService flightLogService) {
        this.flightLogService = flightLogService;
    }

    @GetMapping
    public ApiResponse<List<FlightLog>> list() {
        return ApiResponse.ok("查询飞行日志成功", flightLogService.listLatest());
    }

    @PostMapping
    public ApiResponse<FlightLog> create(@Valid @RequestBody FlightLog flightLog) {
        return ApiResponse.ok("飞行日志新增成功", flightLogService.create(flightLog));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        flightLogService.delete(id);
        return ApiResponse.ok("飞行日志删除成功", null);
    }
}

