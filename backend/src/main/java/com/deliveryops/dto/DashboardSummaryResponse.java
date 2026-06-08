package com.deliveryops.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DashboardSummaryResponse {
    private long totalDeliveries;
    private long totalDrivers;
    private long totalVehicles;
    private long totalCustomers;
    private long pendingDeliveries;
    private long completedDeliveries;
}
