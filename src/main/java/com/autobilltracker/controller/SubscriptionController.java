package com.autobilltracker.controller;

import java.time.LocalDateTime;
import java.util.List;

import com.autobilltracker.entities.User;
import com.autobilltracker.records.*;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.autobilltracker.entities.Subscription;
import com.autobilltracker.services.SubscriptionService;

@RestController("/api/subscriptions")
public class SubscriptionController {

    
    private final SubscriptionService subscriptionService;

    public SubscriptionController(@Lazy SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping("/{userId}")
    public ResponseEntity<?> addSubscription(@PathVariable("userId") Long userId,@RequestParam("timeZone")String timeZone, @RequestBody CreateSubscriptionRequest subscription) {
        return ResponseEntity.ok(new ResponseRecord<>(
                201,
                "New Subscription Entry created...",
                subscriptionService.addSubscription(userId, timeZone,subscription),
                null,
                LocalDateTime.now()
        ));
    }

    @PatchMapping("/{userId}")
    public ResponseEntity<?> updateSubscription(@PathVariable("userId") Long userId, @RequestParam("timeZone")String timeZone, @RequestBody UpdateSubscriptionRequest subscription) {
        return ResponseEntity.ok(new ResponseRecord<>(
                201,
                "Subscription updated successfully...",
                subscriptionService.updateSubscription(userId,timeZone ,subscription),
                null,
                LocalDateTime.now()
        ));
    }

    @DeleteMapping("/{userId}/{subscriptionId}")
    public ResponseEntity<?> deleteSubscription(@PathVariable("userId")Long userId,@PathVariable("subscriptionId") Long subscriptionId) {
        subscriptionService.deleteSubscription(userId,subscriptionId);
        return ResponseEntity.ok( new ResponseRecord<>(
                200,
                "Subscription deleted successfully",
                null,
                null,
                LocalDateTime.now()
        ));
    }

    @GetMapping("/{userId}/{subscriptionId}")
    public ResponseEntity<?> getSubscriptionById(@PathVariable("userId")Long userId,@PathVariable("subscriptionId") Long subscriptionId) {
        return ResponseEntity.ok( new ResponseRecord<>(
                200,
                "Subscription Fetched successfully",
                subscriptionService.getSubscriptionById(userId,subscriptionId),
                null,
                LocalDateTime.now()
        ));
    }

     // Get subscriptions with optional filters
    @PostMapping("/search/{userId}")
    public ResponseEntity<?> getAllSubscriptions(@PathVariable("userId") Long userId ,@RequestBody SearchRequest payloadRecord) {
        Page<Subscription> subscriptions= subscriptionService.getAllSubscriptions(userId,payloadRecord);
        return ResponseEntity.ok( new ResponseRecord<>(
                200,
                "Data retrived successfully",
                subscriptions.getContent(),
                new Meta(
                        subscriptions.getNumber(),
                        subscriptions.getSize(),
                        subscriptions.getTotalElements(),
                        subscriptions.getTotalPages()
                ),
                LocalDateTime.now()
        ));
    }


    @GetMapping("/user/{userId}/summary")
    public ResponseEntity<Double> getMonthlyCost(@PathVariable Long userId) {
        return ResponseEntity.ok(subscriptionService.getMonthlyCostSummary(userId));
    }
}
