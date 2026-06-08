package com.deliveryops.dto;

import com.deliveryops.enums.DeliveryStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class DeliveryResponse {
    private Long id;
    private CustomerResponse customer;
    private StoreResponse store;
    private DriverResponse driver;
    private VehicleResponse vehicle;
    private String address;
    private String city;
    private Double latitude;
    private Double longitude;
    private DeliveryStatus status;
    private LocalDateTime createdAt;
    private LocalDate scheduledDate;
    private List<TaskResponse> tasks;
    private List<DeliveryNoteResponse> notes;
}
