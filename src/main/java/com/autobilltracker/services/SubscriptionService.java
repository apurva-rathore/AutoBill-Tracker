package com.autobilltracker.services;

import java.util.List;
import java.util.Optional;

import com.autobilltracker.records.CreateSubscriptionRequest;
import com.autobilltracker.records.SearchRequest;
import com.autobilltracker.records.UpdateSubscriptionRequest;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import com.autobilltracker.entities.Subscription;

@Lazy
@Service
public interface  SubscriptionService {
    public Subscription addSubscription(Long userId,String timeZone, CreateSubscriptionRequest subscription);
    public Subscription updateSubscription(Long userId,String timeZone, UpdateSubscriptionRequest subscription);
    public void deleteSubscription(Long userId,Long subscriptionId);
    public Optional<Subscription> getSubscriptionById(Long userId, Long subscriptionId);
    public Page<Subscription> getAllSubscriptions(Long userId, SearchRequest payloadRecord);
    public List<Subscription> getFilteredSubscriptions(Long userId, String category, String name, String billingCycle, Boolean upcoming, int days);
    public Double getMonthlyCostSummary(Long userId);

}
