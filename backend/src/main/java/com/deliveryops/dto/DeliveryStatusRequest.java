package com.deliveryops.dto;

import com.deliveryops.enums.DeliveryStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeliveryStatusRequest {

    @NotNull(message = "Status is required")
    private DeliveryStatus status;
}
