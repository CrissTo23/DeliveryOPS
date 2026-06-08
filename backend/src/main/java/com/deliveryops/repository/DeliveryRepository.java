package com.deliveryops.repository;

import com.deliveryops.entity.Delivery;
import com.deliveryops.enums.DeliveryStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    Page<Delivery> findByDriverId(Long driverId, Pageable pageable);

    long countByStatus(DeliveryStatus status);

    Page<Delivery> findByStoreId(Long storeId, Pageable pageable);

    @Query("SELECT d FROM Delivery d WHERE d.customer.city = :city")
    Page<Delivery> findByCustomerCity(@Param("city") String city, Pageable pageable);

    @Query("SELECT d.status, COUNT(d) FROM Delivery d GROUP BY d.status")
    List<Object[]> countGroupedByStatus();

    @Query("SELECT d.driver.id, d.driver.user.firstName, d.driver.user.lastName, COUNT(d) " +
           "FROM Delivery d WHERE d.driver IS NOT NULL GROUP BY d.driver.id, d.driver.user.firstName, d.driver.user.lastName")
    List<Object[]> countByDriver();

    @Query("SELECT d FROM Delivery d WHERE " +
           "(:status IS NULL OR d.status = :status) AND " +
           "(:driverId IS NULL OR d.driver.id = :driverId) AND " +
           "(:date IS NULL OR d.scheduledDate = :date)")
    Page<Delivery> findWithFilters(
            @Param("status") DeliveryStatus status,
            @Param("driverId") Long driverId,
            @Param("date") LocalDate date,
            Pageable pageable
    );
}
