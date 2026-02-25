package com.autobilltracker.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.context.annotation.Lazy;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.autobilltracker.entities.Notification;
import com.autobilltracker.services.NotificationService;

@RestController("/api/notification")
public class NotificationController {
    
    public final NotificationService notificationService;

    public NotificationController(@Lazy NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /***********************************************************************************************************************/
    @PostMapping
    public ResponseEntity<Notification> createNotification(@RequestBody Notification notification) {
        //return ResponseEntity.ok(notificationService.createNotification(notification));
        return null;
    }

    /***********************************************************************************************************************/
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Notification>> getUserNotifications(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.getUserNotifications(userId));
    }

    /***********************************************************************************************************************/
    @GetMapping("/user/{userId}/pending")
    public ResponseEntity<List<Notification>> getPendingNotifications(@PathVariable Long userId) {
        return ResponseEntity.ok(notificationService.getPendingNotifications(userId));
    }

    /***********************************************************************************************************************/
    @PutMapping("/{id}/sent")
    public ResponseEntity<Notification> markAsSent(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.markAsSent(id));
    }

    /***********************************************************************************************************************/
    @DeleteMapping("/cleanup")
    public ResponseEntity<Void> cleanupOldNotifications(@RequestParam String beforeDate) {
        notificationService.deleteOldNotifications(LocalDateTime.parse(beforeDate));
        return ResponseEntity.noContent().build();
    }
    /***********************************************************************************************************************/

}
