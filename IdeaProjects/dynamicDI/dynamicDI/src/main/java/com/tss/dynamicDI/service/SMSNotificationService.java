package com.tss.dynamicDI.service;

import org.springframework.stereotype.Service;

@Service("whatsApp")
public class SMSNotificationService implements NotificationService{
    @Override
    public void sendNotification(String message, String recipient) {
        System.out.println("Sending SMS to : " + recipient + "\nMessage : " + message);
    }
}
