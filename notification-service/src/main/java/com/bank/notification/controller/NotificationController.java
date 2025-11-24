package com.bank.notification.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@Slf4j
public class NotificationController {

    @PostMapping("/send")
    public ResponseEntity<String> send(@RequestBody NotificationRequest request) {
        log.info("NOTIFICATION SENT → {}", request.message());
        return ResponseEntity.ok("Notification sent: " + request.message());
    }
}

record NotificationRequest(String message) {}