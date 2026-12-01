package com.Spring.carRental.service.payment;

import org.springframework.stereotype.Component;

@Component
public class CardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " by card.");
    }
}