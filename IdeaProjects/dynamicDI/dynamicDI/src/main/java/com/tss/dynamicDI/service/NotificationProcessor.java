package com.tss.dynamicDI.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class NotificationProcessor {
    private final Map<String , NotificationService> notificationServices;
    private final NotificationService defaultNotifier;

    public void send(String type , String message , String recipient){
        NotificationService notificationService =notificationServices.get(type);

        if(notificationService == null)
        {
            defaultNotifier.sendNotification(message, recipient);
//            throw  new RuntimeException("Invalid type...");
            return;
        }


        notificationService.sendNotification(message , recipient);
    }
}
