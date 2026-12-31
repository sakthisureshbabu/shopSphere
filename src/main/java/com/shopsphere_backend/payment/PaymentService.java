package com.shopsphere_backend.payment;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final PaymentProvider paymentProvider;

    public PaymentService(PaymentProvider paymentProvider) {
        this.paymentProvider = paymentProvider;
    }

    public void makePayment() {
        paymentProvider.processPayment();
    }
}
