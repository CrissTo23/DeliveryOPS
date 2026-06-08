package com.deliveryops.dto;

import com.deliveryops.enums.TaskPriority;
import com.deliveryops.enums.TaskStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TaskResponse {
    private Long id;
    private String taskType;
    private String title;
    private String description;
    private TaskStatus status;
    private TaskPriority priority;
    private LocalDateTime createdAt;
    private Long deliveryId;
    private String pickupLocation;
    private String deliveryWindow;
    private String maintenanceType;
}
