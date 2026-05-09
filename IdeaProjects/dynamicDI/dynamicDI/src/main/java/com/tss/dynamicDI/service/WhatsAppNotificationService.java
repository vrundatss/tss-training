package com.tss.dynamicDI.service;

import org.springframework.stereotype.Service;

@Service("sms")
public class WhatsAppNotificationService implements NotificationService{
    @Override
    public void sendNotification(String message, String recipient) {
        System.out.println("Sending WhatsApp message to : " + recipient + "\nMessage : " + message);

    }
}
