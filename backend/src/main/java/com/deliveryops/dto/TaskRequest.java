package com.deliveryops.dto;

import com.deliveryops.enums.TaskPriority;
import com.deliveryops.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskRequest {

    @NotBlank(message = "Task type is required")
    private String taskType; // PICKUP, DELIVERY, MAINTENANCE

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    private TaskStatus status = TaskStatus.TODO;

    private TaskPriority priority = TaskPriority.MEDIUM;

    @NotNull(message = "Delivery is required")
    private Long deliveryId;

    // fields for subclasses
    private String pickupLocation;
    private String deliveryWindow;
    private String maintenanceType;
}
