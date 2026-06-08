package com.deliveryops.service;

import com.deliveryops.dto.DriverRequest;
import com.deliveryops.dto.DriverResponse;
import com.deliveryops.dto.DtoMapper;
import com.deliveryops.entity.Driver;
import com.deliveryops.entity.User;
import com.deliveryops.exception.BadRequestException;
import com.deliveryops.exception.ResourceNotFoundException;
import com.deliveryops.repository.DriverRepository;
import com.deliveryops.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DriverService {

    private final DriverRepository driverRepository;
    private final UserRepository userRepository;

    public List<DriverResponse> findAll() {
        return driverRepository.findAll().stream()
                .map(DtoMapper::toDriverResponse)
                .collect(Collectors.toList());
    }

    public DriverResponse findById(Long id) {
        Driver driver = driverRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found"));
        return DtoMapper.toDriverResponse(driver);
    }

    public DriverResponse create(DriverRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (driverRepository.findByUserId(user.getId()).isPresent()) {
            throw new BadRequestException("User is already a driver");
        }

        Driver driver = new Driver();
        driver.setUser(user);
        driver.setPhone(request.getPhone());
        driver.setLicenseNumber(request.getLicenseNumber());
        driver.setActive(request.isActive());

        return DtoMapper.toDriverResponse(driverRepository.save(driver));
    }

    public DriverResponse update(Long id, DriverRequest request) {
        Driver driver = driverRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found"));

        driver.setPhone(request.getPhone());
        driver.setLicenseNumber(request.getLicenseNumber());
        driver.setActive(request.isActive());

        return DtoMapper.toDriverResponse(driverRepository.save(driver));
    }

    public void delete(Long id) {
        if (!driverRepository.existsById(id)) {
            throw new ResourceNotFoundException("Driver not found");
        }
        driverRepository.deleteById(id);
    }
}
