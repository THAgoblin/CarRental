package com.Spring.carRental.repository;

import com.Spring.carRental.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarRepository extends JpaRepository<Car, Long> {
}