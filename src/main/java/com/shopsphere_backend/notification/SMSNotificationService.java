package com.shopsphere_backend.notification;

import org.springframework.stereotype.Component;

@Component
public class SMSNotificationService implements NotificationService{
    
    @Override
    public void sendNotification() {
        System.out.println("SMS Notification sent!");
    }
}
