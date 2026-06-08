package com.deliveryops.dto;

import com.deliveryops.enums.DeliveryStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CountByStatusResponse {
    private DeliveryStatus status;
    private long count;
}
