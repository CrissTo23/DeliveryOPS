package com.deliveryops.service;

import com.deliveryops.dto.DtoMapper;
import com.deliveryops.dto.VehicleRequest;
import com.deliveryops.dto.VehicleResponse;
import com.deliveryops.entity.Vehicle;
import com.deliveryops.exception.ResourceNotFoundException;
import com.deliveryops.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public List<VehicleResponse> findAll() {
        return vehicleRepository.findAll().stream()
                .map(DtoMapper::toVehicleResponse)
                .collect(Collectors.toList());
    }

    public VehicleResponse findById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));
        return DtoMapper.toVehicleResponse(vehicle);
    }

    public VehicleResponse create(VehicleRequest request) {
        Vehicle vehicle = new Vehicle();
        vehicle.setPlateNumber(request.getPlateNumber());
        vehicle.setModel(request.getModel());
        vehicle.setCapacityKg(request.getCapacityKg());
        vehicle.setStatus(request.getStatus());
        return DtoMapper.toVehicleResponse(vehicleRepository.save(vehicle));
    }

    public VehicleResponse update(Long id, VehicleRequest request) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found"));
        vehicle.setPlateNumber(request.getPlateNumber());
        vehicle.setModel(request.getModel());
        vehicle.setCapacityKg(request.getCapacityKg());
        vehicle.setStatus(request.getStatus());
        return DtoMapper.toVehicleResponse(vehicleRepository.save(vehicle));
    }

    public void delete(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicle not found");
        }
        vehicleRepository.deleteById(id);
    }
}
