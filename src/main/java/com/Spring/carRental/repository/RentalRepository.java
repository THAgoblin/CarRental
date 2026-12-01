
package com.Spring.carRental.repository;

import com.Spring.carRental.model.Rental;
import com.Spring.carRental.model.RentalStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    boolean existsByCustomerId(Long customerId);


    //vehicleId = the path Rental → vehicle → id.



    //status = status field directly inside Rental.

     Optional <Rental>  findByVehicleIdAndStatus(
               Long vehicleId //inside Rental : vehicleId represents the path Rental → vehicle → id.
             , RentalStatus status //inside Rental as @Enumerated
    );

}