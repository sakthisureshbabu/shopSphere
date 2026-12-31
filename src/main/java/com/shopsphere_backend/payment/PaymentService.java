package com.shopsphere_backend.payment;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final PaymentGateway paymentGateway;

    public  PaymentService(PaymentGateway paymentGateway) {
        this.paymentGateway = paymentGateway;
    }

    public void makePayment() {
        paymentGateway.initialize();
        paymentGateway.cleanup();
        paymentGateway.processPayment();
    }
}
