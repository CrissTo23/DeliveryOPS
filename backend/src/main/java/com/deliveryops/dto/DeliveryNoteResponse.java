package com.deliveryops.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class DeliveryNoteResponse {
    private Long id;
    private String content;
    private LocalDateTime createdAt;
}
