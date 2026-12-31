package com.shopsphere_backend.payment;

import org.springframework.stereotype.Component;

@Component
public class PaymentGateway {
    
    public void initialize() {
        System.out.println("PaymentGateway initialized");
    }

    public void cleanup() {
        System.out.println("PaymentGateway resources released!");
    }

    public void processPayment() {
        System.out.println("Payment Processed");
    }
}
