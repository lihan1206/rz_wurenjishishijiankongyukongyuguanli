package com.ruanzhu.uavmonitor.controller;

import com.ruanzhu.uavmonitor.common.ApiResponse;
import com.ruanzhu.uavmonitor.service.DashboardService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/summary")
    public ApiResponse<DashboardService.DashboardSummary> summary() {
        return ApiResponse.ok("查询概览成功", dashboardService.getSummary());
    }
}

