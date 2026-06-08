package com.deliveryops.repository;

import com.deliveryops.entity.OperationalTask;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationalTaskRepository extends JpaRepository<OperationalTask, Long> {
}
