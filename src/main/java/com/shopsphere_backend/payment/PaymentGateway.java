package com.shopsphere_backend.payment;

import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class PaymentGateway {
    
    @PostConstruct
    public void initialize() {
        System.out.println("PaymentGateway initialized");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("PaymentGateway resources released!");
    }

    public void processPayment() {
        System.out.println("Payment Processed");
    }
}
