
package com.Spring.carRental.service.payment;

// @Service: Marks this class as a Spring service.
// @Transactional: Keeps database operations consistent.
// PaymentRecord: Stores payment information.
// PaymentRecordRepository: Saves and checks payments.
// RentalRepository: Finds the rental being paid for.

import com.Spring.carRental.model.*;
import com.Spring.carRental.repository.PaymentRecordRepository;
import com.Spring.carRental.repository.RentalRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRecordRepository paymentRepository;
    private final RentalRepository rentalRepository;

    // Constructor injection.
    public PaymentService( PaymentRecordRepository paymentRepository, RentalRepository rentalRepository) {
        this.paymentRepository = paymentRepository;
        this.rentalRepository = rentalRepository;
    }

    // Retrieves all payment records.
    public List<PaymentRecord> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Processes payment for a specific rental.
    @Transactional
    public PaymentRecord processPayment(Long rentalId, PaymentMethod method) {

        // Find the of the rental vehicle wanted to be rented.
        Rental rental = rentalRepository.findById(rentalId)
                .orElseThrow(() -> new RuntimeException("Rental not found!"));

        //CONDITIONS

        // Only active rentals can be paid.
        if (rental.getStatus() != RentalStatus.ACTIVE) {
            throw new IllegalStateException( "This rental has already been returned!" );
        }

        // Validate payment method.
        if (method == null) {
            throw new IllegalArgumentException( "Payment method is required!" );
        }

        // Prevent duplicate successful payments.
        boolean alreadyPaid = paymentRepository.existsByRentalIdAndStatus( rentalId, PaymentStatus.PAID );
        if (alreadyPaid) { throw new IllegalStateException( "This rental has already been paid!" ); }

        // CREATE the payment.
        PaymentRecord payment = new PaymentRecord( rental, rental.getTotalPrice(), method );

        //SAVE the payment
        return paymentRepository.save(payment);
    }
}
