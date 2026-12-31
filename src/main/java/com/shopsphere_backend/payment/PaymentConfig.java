package com.shopsphere_backend.payment;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

@Configuration
public class PaymentConfig {
    
    @Bean
    @Primary    
    public PaymentProvider razorpayProvider() {
        return new RazorpayProvider();
    }

    @Bean
    public PaymentProvider stripeProvider() {
        return new StripeProvider();
    }
}