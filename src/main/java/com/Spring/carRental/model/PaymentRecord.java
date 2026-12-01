
package com.Spring.carRental.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.AccessLevel;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class PaymentRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "rental_id")
    private Rental rental;

    private double amount;

    @Enumerated(EnumType.STRING)
    private PaymentMethod method;

    private LocalDateTime paymentDate;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    protected PaymentRecord() {
        System.out.println(  PaymentStatus.FAILED);
    }

    public PaymentRecord(Rental rental, double amount, PaymentMethod method) {
        this.rental = rental;
        this.amount = amount;
        this.method = method;
        this.paymentDate = LocalDateTime.now();
        this.status = PaymentStatus.PAID;
    }
}
