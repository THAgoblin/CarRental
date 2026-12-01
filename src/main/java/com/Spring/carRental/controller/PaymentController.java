package com.Spring.carRental.controller;

// @RestController: Handles HTTP requests and returns JSON.
// @RequestMapping: Defines the base URL.
// @PostMapping: Processes a payment.
// @GetMapping: Retrieves all payment records.
// @RequestBody: Converts JSON into a Java object.
// @PathVariable: Reads a value from the URL.

import com.Spring.carRental.model.PaymentMethod;
import com.Spring.carRental.model.PaymentRecord;
import com.Spring.carRental.service.payment.PaymentService;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@CrossOrigin(origins = "http://localhost:63342")
public class PaymentController {

    private final PaymentService paymentService;

    // Constructor injection.
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Retrieves all payment records.
    @GetMapping
    public List<PaymentRecord> getAllPayments() {
        return paymentService.getAllPayments();
    }

    // Processes payment for a specific rental.
    @PostMapping("/{rentalId}")
    public PaymentRecord processPayment( @PathVariable Long rentalId, @RequestBody PaymentRequest request) {
        return paymentService.processPayment( rentalId, request.getMethod() );
    }

    // Receives the selected payment method.
    @Setter
    @Getter
    public static class PaymentRequest {

        private PaymentMethod method;

    }
}