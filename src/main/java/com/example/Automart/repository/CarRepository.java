package com.example.Automart.repository;

import com.example.Automart.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    @Query("SELECT COUNT(c) FROM Car c")
    long countTotalCars();

    @Query("SELECT COUNT(c) FROM Car c WHERE c.status = 'approved'")
    long countApprovedCars();

    @Query("SELECT COUNT(c) FROM Car c WHERE c.status = 'pending'")
    long countPendingCars();
}
