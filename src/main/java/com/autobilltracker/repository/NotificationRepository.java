package com.autobilltracker.repository;

import com.autobilltracker.entities.Notification;

import org.springframework.data.jpa.repository.JpaRepository;

public interface  NotificationRepository extends JpaRepository<Notification, Long> {
    
}
