package com.deliveryops.dto;

import com.deliveryops.entity.*;
import com.deliveryops.enums.RoleName;

import java.util.List;
import java.util.stream.Collectors;

public class DtoMapper {

    private DtoMapper() {}

    public static UserResponse toUserResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setRegistrationDate(user.getRegistrationDate());
        response.setProfileImageUrl(user.getProfileImageUrl());
        response.setRoles(user.getRoles().stream()
                .map(r -> r.getName().name())
                .collect(Collectors.toList()));
        return response;
    }

    public static DriverResponse toDriverResponse(Driver driver) {
        DriverResponse response = new DriverResponse();
        response.setId(driver.getId());
        response.setUserId(driver.getUser().getId());
        response.setFirstName(driver.getUser().getFirstName());
        response.setLastName(driver.getUser().getLastName());
        response.setEmail(driver.getUser().getEmail());
        response.setPhone(driver.getPhone());
        response.setLicenseNumber(driver.getLicenseNumber());
        response.setActive(driver.isActive());
        return response;
    }

    public static VehicleResponse toVehicleResponse(Vehicle vehicle) {
        VehicleResponse response = new VehicleResponse();
        response.setId(vehicle.getId());
        response.setPlateNumber(vehicle.getPlateNumber());
        response.setModel(vehicle.getModel());
        response.setCapacityKg(vehicle.getCapacityKg());
        response.setStatus(vehicle.getStatus());
        return response;
    }

    public static StoreResponse toStoreResponse(Store store) {
        StoreResponse response = new StoreResponse();
        response.setId(store.getId());
        response.setName(store.getName());
        response.setAddress(store.getAddress());
        response.setCity(store.getCity());
        return response;
    }

    public static CustomerResponse toCustomerResponse(Customer customer) {
        CustomerResponse response = new CustomerResponse();
        response.setId(customer.getId());
        response.setName(customer.getName());
        response.setEmail(customer.getEmail());
        response.setPhone(customer.getPhone());
        response.setAddress(customer.getAddress());
        response.setCity(customer.getCity());
        return response;
    }

    public static DeliveryResponse toDeliveryResponse(Delivery delivery) {
        DeliveryResponse response = new DeliveryResponse();
        response.setId(delivery.getId());
        response.setCustomer(toCustomerResponse(delivery.getCustomer()));
        response.setStore(toStoreResponse(delivery.getStore()));
        if (delivery.getDriver() != null) {
            response.setDriver(toDriverResponse(delivery.getDriver()));
        }
        if (delivery.getVehicle() != null) {
            response.setVehicle(toVehicleResponse(delivery.getVehicle()));
        }
        response.setAddress(delivery.getAddress());
        response.setCity(delivery.getCity());
        response.setLatitude(delivery.getLatitude());
        response.setLongitude(delivery.getLongitude());
        response.setStatus(delivery.getStatus());
        response.setCreatedAt(delivery.getCreatedAt());
        response.setScheduledDate(delivery.getScheduledDate());
        if (delivery.getTasks() != null) {
            response.setTasks(delivery.getTasks().stream()
                    .map(DtoMapper::toTaskResponse)
                    .collect(Collectors.toList()));
        }
        if (delivery.getNotes() != null) {
            response.setNotes(delivery.getNotes().stream()
                    .map(DtoMapper::toNoteResponse)
                    .collect(Collectors.toList()));
        }
        return response;
    }

    public static TaskResponse toTaskResponse(OperationalTask task) {
        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus());
        response.setPriority(task.getPriority());
        response.setCreatedAt(task.getCreatedAt());
        if (task.getDelivery() != null) {
            response.setDeliveryId(task.getDelivery().getId());
        }
        if (task instanceof PickupTask pickup) {
            response.setTaskType("PICKUP");
            response.setPickupLocation(pickup.getPickupLocation());
        } else if (task instanceof DeliveryTask deliveryTask) {
            response.setTaskType("DELIVERY");
            response.setDeliveryWindow(deliveryTask.getDeliveryWindow());
        } else if (task instanceof MaintenanceTask maintenance) {
            response.setTaskType("MAINTENANCE");
            response.setMaintenanceType(maintenance.getMaintenanceType());
        }
        return response;
    }

    public static DeliveryNoteResponse toNoteResponse(DeliveryNote note) {
        DeliveryNoteResponse response = new DeliveryNoteResponse();
        response.setId(note.getId());
        response.setContent(note.getContent());
        response.setCreatedAt(note.getCreatedAt());
        return response;
    }

    public static <T> PageResponse<T> toPageResponse(org.springframework.data.domain.Page<T> page) {
        PageResponse<T> response = new PageResponse<>();
        response.setContent(page.getContent());
        response.setPage(page.getNumber());
        response.setSize(page.getSize());
        response.setTotalElements(page.getTotalElements());
        response.setTotalPages(page.getTotalPages());
        return response;
    }

    public static boolean hasRole(User user, RoleName roleName) {
        return user.getRoles().stream()
                .anyMatch(r -> r.getName() == roleName);
    }
}
