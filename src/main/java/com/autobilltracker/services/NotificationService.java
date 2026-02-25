package com.autobilltracker.services;

import java.util.List;

import com.autobilltracker.records.CreateNotificationRequest;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import com.autobilltracker.entities.Notification;
import java.time.LocalDateTime;

@Lazy
@Service
public interface  NotificationService {
    
    public Notification createNotification(Long userId, Long subscriptionId, Long nextBillingDateEpoch, String template, String subscriptionName, String timeZone);
    
    public List<Notification> getUserNotifications(Long userId);
    
    public List<Notification> getPendingNotifications(Long userId);
    
    public Notification markAsSent(Long id);
    
    public void deleteOldNotifications(LocalDateTime beforeDate);
}
