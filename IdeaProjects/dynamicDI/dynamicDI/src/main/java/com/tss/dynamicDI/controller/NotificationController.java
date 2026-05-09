package com.tss.dynamicDI.controller;

import com.tss.dynamicDI.service.NotificationProcessor;
import com.tss.dynamicDI.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app")
@RequiredArgsConstructor
public class NotificationController {

//    private final NotificationService notificationService;
//    @Autowired
    private final NotificationProcessor notificationProcessor;
    //always use sms notification
    //if no one then use primary
    //if both then it will use qualifier

//    public NotificationController(@Qualifier("sms") NotificationService notificationService) {
//        this.notificationService = notificationService;
//    }

    @PostMapping("/notify")
    public void sendNotification(
            @RequestParam String message,
            @RequestParam String recipient,
            @RequestParam(required = false) String type
    ){
//        notificationService.sendNotification(message, recipient);
        notificationProcessor.send(type , message , recipient);
    }

}
