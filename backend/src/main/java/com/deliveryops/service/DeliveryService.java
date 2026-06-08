package com.deliveryops.service;

import com.deliveryops.dto.*;
import com.deliveryops.entity.*;
import com.deliveryops.enums.DeliveryStatus;
import com.deliveryops.enums.RoleName;
import com.deliveryops.enums.VehicleStatus;
import com.deliveryops.exception.BadRequestException;
import com.deliveryops.exception.ResourceNotFoundException;
import com.deliveryops.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final CustomerRepository customerRepository;
    private final StoreRepository storeRepository;
    private final DriverRepository driverRepository;
    private final VehicleRepository vehicleRepository;
    private final CurrentUserService currentUserService;
    private final ExternalApiService externalApiService;

    public PageResponse<DeliveryResponse> findAll(DeliveryStatus status, Long driverId, Long storeId,
                                                   String city, LocalDate date, int page, int size) {
        User currentUser = currentUserService.getCurrentUser();
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Delivery> result;

        // Driver sees only own deliveries
        if (DtoMapper.hasRole(currentUser, RoleName.DRIVER) &&
                !DtoMapper.hasRole(currentUser, RoleName.ADMIN) &&
                !DtoMapper.hasRole(currentUser, RoleName.DISPATCHER)) {
            Driver driver = driverRepository.findByUserId(currentUser.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Driver profile not found"));
            result = deliveryRepository.findByDriverId(driver.getId(), pageRequest);
        } else if (status != null || driverId != null || date != null) {
            result = deliveryRepository.findWithFilters(status, driverId, date, pageRequest);
        } else if (storeId != null) {
            result = deliveryRepository.findByStoreId(storeId, pageRequest);
        } else if (city != null && !city.isBlank()) {
            result = deliveryRepository.findByCustomerCity(city, pageRequest);
        } else {
            result = deliveryRepository.findAll(pageRequest);
        }

        Page<DeliveryResponse> mapped = result.map(DtoMapper::toDeliveryResponse);
        return DtoMapper.toPageResponse(mapped);
    }

    public DeliveryResponse findById(Long id) {
        Delivery delivery = getDeliveryOrThrow(id);
        checkDriverAccess(delivery);
        return DtoMapper.toDeliveryResponse(delivery);
    }

    public DeliveryResponse create(DeliveryRequest request) {
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        Store store = storeRepository.findById(request.getStoreId())
                .orElseThrow(() -> new ResourceNotFoundException("Store not found"));

        Delivery delivery = new Delivery();
        delivery.setCustomer(customer);
        delivery.setStore(store);
        delivery.setAddress(request.getAddress());
        delivery.setCity(request.getCity());
        delivery.setScheduledDate(request.getScheduledDate());
        delivery.setStatus(DeliveryStatus.CREATED);

        // try geocoding the address
        try {
            GeocodeResponse geo = externalApiService.geocode(request.getAddress() + ", " + request.getCity());
            delivery.setLatitude(geo.getLatitude());
            delivery.setLongitude(geo.getLongitude());
        } catch (Exception ignored) {
            // geocoding is optional, delivery still works
        }

        return DtoMapper.toDeliveryResponse(deliveryRepository.save(delivery));
    }

    public DeliveryResponse update(Long id, DeliveryRequest request) {
        Delivery delivery = getDeliveryOrThrow(id);

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
        Store store = storeRepository.findById(request.getStoreId())
                .orElseThrow(() -> new ResourceNotFoundException("Store not found"));

        delivery.setCustomer(customer);
        delivery.setStore(store);
        delivery.setAddress(request.getAddress());
        delivery.setCity(request.getCity());
        delivery.setScheduledDate(request.getScheduledDate());

        return DtoMapper.toDeliveryResponse(deliveryRepository.save(delivery));
    }

    public DeliveryResponse assign(Long id, DeliveryAssignRequest request) {
        Delivery delivery = getDeliveryOrThrow(id);

        Driver driver = driverRepository.findById(request.getDriverId())
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found"));
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));

        if (vehicle.getStatus() != VehicleStatus.AVAILABLE) {
            throw new BadRequestException("Vehicle is not available");
        }

        delivery.setDriver(driver);
        delivery.setVehicle(vehicle);
        delivery.setStatus(DeliveryStatus.ASSIGNED);

        vehicle.setStatus(VehicleStatus.IN_USE);
        vehicleRepository.save(vehicle);

        return DtoMapper.toDeliveryResponse(deliveryRepository.save(delivery));
    }

    public DeliveryResponse updateStatus(Long id, DeliveryStatusRequest request) {
        Delivery delivery = getDeliveryOrThrow(id);
        checkDriverAccess(delivery);

        delivery.setStatus(request.getStatus());

        if (request.getStatus() == DeliveryStatus.COMPLETED && delivery.getVehicle() != null) {
            Vehicle vehicle = delivery.getVehicle();
            vehicle.setStatus(VehicleStatus.AVAILABLE);
            vehicleRepository.save(vehicle);
        }

        return DtoMapper.toDeliveryResponse(deliveryRepository.save(delivery));
    }

    public void delete(Long id) {
        if (!deliveryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Delivery not found");
        }
        deliveryRepository.deleteById(id);
    }

    private Delivery getDeliveryOrThrow(Long id) {
        return deliveryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Delivery not found"));
    }

    private void checkDriverAccess(Delivery delivery) {
        User currentUser = currentUserService.getCurrentUser();
        if (DtoMapper.hasRole(currentUser, RoleName.DRIVER) &&
                !DtoMapper.hasRole(currentUser, RoleName.ADMIN) &&
                !DtoMapper.hasRole(currentUser, RoleName.DISPATCHER)) {
            Driver driver = driverRepository.findByUserId(currentUser.getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Driver profile not found"));
            if (delivery.getDriver() == null || !delivery.getDriver().getId().equals(driver.getId())) {
                throw new BadRequestException("You can only access your own deliveries");
            }
        }
    }
}
