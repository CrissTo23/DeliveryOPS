package com.deliveryops.controller;

import com.deliveryops.dto.CountByDriverResponse;
import com.deliveryops.dto.CountByStatusResponse;
import com.deliveryops.dto.DashboardSummaryResponse;
import com.deliveryops.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/summary")
    public DashboardSummaryResponse summary() {
        return dashboardService.getSummary();
    }

    @GetMapping("/deliveries-by-status")
    public List<CountByStatusResponse> deliveriesByStatus() {
        return dashboardService.countByStatus();
    }

    @GetMapping("/deliveries-by-driver")
    public List<CountByDriverResponse> deliveriesByDriver() {
        return dashboardService.countByDriver();
    }
}
