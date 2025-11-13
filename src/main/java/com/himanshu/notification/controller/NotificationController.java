package com.himanshu.notification.controller;

import  com.himanshu.notification.model.NotificationRequestDTO;
import com.himanshu.notification.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> sendNotification(@RequestBody NotificationRequestDTO request) {
        service.sendNotification(request);
        return ResponseEntity.ok("Notification sent successfully!");
    }

}
