package com.deliveryops.service;

import com.deliveryops.dto.CountByDriverResponse;
import com.deliveryops.dto.CountByStatusResponse;
import com.deliveryops.dto.DashboardSummaryResponse;
import com.deliveryops.enums.DeliveryStatus;
import com.deliveryops.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final DeliveryRepository deliveryRepository;
    private final DriverRepository driverRepository;
    private final VehicleRepository vehicleRepository;
    private final CustomerRepository customerRepository;

    public DashboardSummaryResponse getSummary() {
        long completed = deliveryRepository.countByStatus(DeliveryStatus.COMPLETED);
        long cancelled = deliveryRepository.countByStatus(DeliveryStatus.CANCELLED);

        DashboardSummaryResponse summary = new DashboardSummaryResponse();
        summary.setTotalDeliveries(deliveryRepository.count());
        summary.setTotalDrivers(driverRepository.count());
        summary.setTotalVehicles(vehicleRepository.count());
        summary.setTotalCustomers(customerRepository.count());
        summary.setCompletedDeliveries(completed);
        summary.setPendingDeliveries(deliveryRepository.count() - completed - cancelled);
        return summary;
    }

    public List<CountByStatusResponse> countByStatus() {
        return deliveryRepository.countGroupedByStatus().stream()
                .map(row -> {
                    CountByStatusResponse item = new CountByStatusResponse();
                    item.setStatus((DeliveryStatus) row[0]);
                    item.setCount((Long) row[1]);
                    return item;
                })
                .collect(Collectors.toList());
    }

    public List<CountByDriverResponse> countByDriver() {
        return deliveryRepository.countByDriver().stream()
                .map(row -> {
                    CountByDriverResponse item = new CountByDriverResponse();
                    item.setDriverId((Long) row[0]);
                    item.setDriverName(row[1] + " " + row[2]);
                    item.setCount((Long) row[3]);
                    return item;
                })
                .collect(Collectors.toList());
    }
}
