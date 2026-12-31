package com.shopsphere_backend.payment;

public class RazorpayProvider implements PaymentProvider {
    @Override
    public void processPayment() {
        System.out.println("Payment processed using Razorpay");
    }
}
