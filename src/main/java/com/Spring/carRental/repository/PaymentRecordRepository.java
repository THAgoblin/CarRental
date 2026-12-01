
package com.Spring.carRental.repository;

// JpaRepository provides database operations.
// PaymentRecord represents a saved payment.
// existsByRentalIdAndStatus checks whether a rental has a payment with a given status.

import com.Spring.carRental.model.PaymentRecord;
import com.Spring.carRental.model.PaymentStatus;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRecordRepository extends JpaRepository<PaymentRecord, Long> {

    // rentalId + (Paid or Failed) , to check if the rented vehicle EXISTS or not and  if the Vehicle is paid or noT
    // we wrote this out of necessity , to not duplicate ones that have PAID status , and for the one who
    // have not paid to pay to mar as returned
    boolean existsByRentalIdAndStatus(Long rentalId, PaymentStatus status);
}
