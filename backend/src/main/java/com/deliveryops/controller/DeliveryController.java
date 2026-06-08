package com.deliveryops.controller;

import com.deliveryops.dto.*;
import com.deliveryops.enums.DeliveryStatus;
import com.deliveryops.service.DeliveryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryService deliveryService;

    @GetMapping
    public PageResponse<DeliveryResponse> findAll(
            @RequestParam(required = false) DeliveryStatus status,
            @RequestParam(required = false) Long driverId,
            @RequestParam(required = false) Long storeId,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return deliveryService.findAll(status, driverId, storeId, city, date, page, size);
    }

    @GetMapping("/{id}")
    public DeliveryResponse findById(@PathVariable Long id) {
        return deliveryService.findById(id);
    }

    @PostMapping
    public DeliveryResponse create(@Valid @RequestBody DeliveryRequest request) {
        return deliveryService.create(request);
    }

    @PutMapping("/{id}")
    public DeliveryResponse update(@PathVariable Long id, @Valid @RequestBody DeliveryRequest request) {
        return deliveryService.update(id, request);
    }

    @PatchMapping("/{id}/assign")
    public DeliveryResponse assign(@PathVariable Long id, @Valid @RequestBody DeliveryAssignRequest request) {
        return deliveryService.assign(id, request);
    }

    @PatchMapping("/{id}/status")
    public DeliveryResponse updateStatus(@PathVariable Long id, @Valid @RequestBody DeliveryStatusRequest request) {
        return deliveryService.updateStatus(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        deliveryService.delete(id);
    }
}
