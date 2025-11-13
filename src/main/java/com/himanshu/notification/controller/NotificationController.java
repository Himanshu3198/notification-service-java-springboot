package com.himanshu.notification.controller;

import  com.himanshu.notification.model.NotificationRequestDTO;
import com.himanshu.notification.service.NotificationService;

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
