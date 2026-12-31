package com.shopsphere_backend.payment;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    @Bean(
        initMethod = "initialize",
        destroyMethod = "cleanup"
    )
    public PaymentGateway paymentGateway() {
        return new PaymentGateway();
    }
}