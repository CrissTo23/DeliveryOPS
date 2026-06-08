package com.deliveryops.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DriverRequest {

    @NotNull(message = "User is required")
    private Long userId;

    @NotBlank(message = "Phone is required")
    private String phone;

    private String licenseNumber;

    private boolean active = true;
}
