package com.shopsphere_backend.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.shopsphere_backend.notification.NotificationService;
import com.shopsphere_backend.payment.PaymentService;

@Service
public class OrderService {
    private final PaymentService paymentService;
    private final NotificationService notificationService;

    public OrderService(
        @Qualifier("SMSNotificationService")
        NotificationService notificationService, PaymentService paymentService) {
        this.notificationService = notificationService;
        this.paymentService = paymentService;
    }

    public void placeOrder() {
        System.out.println("Order placed!!");
        notificationService.sendNotification();
        paymentService.makePayment();
    }
}