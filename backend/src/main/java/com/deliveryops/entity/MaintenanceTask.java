package com.deliveryops.entity;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("MAINTENANCE")
@Getter
@Setter
@NoArgsConstructor
public class MaintenanceTask extends OperationalTask {

    @Column(name = "maintenance_type")
    private String maintenanceType;
}
