package com.ruanzhu.uavmonitor.controller;

import com.ruanzhu.uavmonitor.common.ApiResponse;
import com.ruanzhu.uavmonitor.domain.RealtimePosition;
import com.ruanzhu.uavmonitor.service.RealtimePositionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/positions")
public class RealtimePositionController {

    private final RealtimePositionService realtimePositionService;

    public RealtimePositionController(RealtimePositionService realtimePositionService) {
        this.realtimePositionService = realtimePositionService;
    }

    @GetMapping("/latest")
    public ApiResponse<List<RealtimePosition>> latest() {
        return ApiResponse.ok("查询实时位置成功", realtimePositionService.listLatestByDrone());
    }

    @GetMapping("/{droneId}/history")
    public ApiResponse<List<RealtimePosition>> history(@PathVariable String droneId) {
        return ApiResponse.ok("查询历史轨迹成功", realtimePositionService.listHistory(droneId));
    }

    @PostMapping
    public ApiResponse<RealtimePosition> create(@Valid @RequestBody RealtimePosition position) {
        return ApiResponse.ok("位置上报成功", realtimePositionService.create(position));
    }
}

