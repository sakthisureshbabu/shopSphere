package com.shopsphere_backend.payment;

public class StripeProvider implements PaymentProvider {
    
    @Override
    public void processPayment() {
        System.out.println("Payment processed using Stripe");
    }
}
