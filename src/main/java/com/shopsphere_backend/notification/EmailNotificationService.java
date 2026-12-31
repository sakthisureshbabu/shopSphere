package com.shopsphere_backend.notification;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Primary
public class EmailNotificationService implements NotificationService{
    
    @Override
    public void sendNotification() {
        System.out.println("Email notification sent!");
    }
}