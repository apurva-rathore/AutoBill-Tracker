package com.autobilltracker.services.serviceImpl;
import java.time.DateTimeException;
import java.time.Instant;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import com.autobilltracker.specification.builder.SpecificationBuilder;
import com.autobilltracker.entities.User;
import com.autobilltracker.enums.BillingCycle;
import com.autobilltracker.exceptions.custom.BadRequestException;
import com.autobilltracker.exceptions.custom.InvalidSubscriptionRequestException;
import com.autobilltracker.exceptions.custom.ResouceNotFoundException;
import com.autobilltracker.records.CreateSubscriptionRequest;
import com.autobilltracker.records.SearchRequest;
import com.autobilltracker.records.UpdateSubscriptionRequest;
import com.autobilltracker.repository.SubscriptionRepository;
import com.autobilltracker.repository.UserRepository;
import com.autobilltracker.services.NotificationService;
import com.autobilltracker.util.AutoBillTrackerUtil;
import jakarta.transaction.Transactional;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.autobilltracker.entities.Subscription;
import com.autobilltracker.services.SubscriptionService;

@Lazy
@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;
    private final SpecificationBuilder specBuilder;
    private final AutoBillTrackerUtil autoBillTrackerUtil;
    private final NotificationService notificationService;
    public SubscriptionServiceImpl(@Lazy SubscriptionRepository subscriptionRepository,
                                   @Lazy UserRepository userRepository,
                                   @Lazy SpecificationBuilder specBuilder,
                                   @Lazy AutoBillTrackerUtil autoBillTrackerUtil,
                                   @Lazy NotificationService notificationService) {
        this.subscriptionRepository=subscriptionRepository;
        this.userRepository=userRepository;
        this.specBuilder=specBuilder;
        this.autoBillTrackerUtil = autoBillTrackerUtil;
        this.notificationService = notificationService;
    }

    /********************************************************************************************************************/
    @Override
    public Subscription addSubscription(Long userId,String timezone, CreateSubscriptionRequest request) {
        validateRequest(request.name(),request.amount(),request.currency(),request.billingCycle(),timezone);
        Subscription subscription= subscriptionRepository.save(new Subscription(userId,
                request.name(),
                request.category(),
                request.currency(),
                request.amount(),
                request.billingCycle(),
                request.startDate()==null?null:autoBillTrackerUtil.convertDateToEpooch(autoBillTrackerUtil.calNextBillingDate(request.billingCycle(),autoBillTrackerUtil.resolveStartDate(request.startDate(),timezone)),timezone),
                request.notes()==null?null:request.notes(),
                Instant.now().toEpochMilli(),
                Instant.now().toEpochMilli(),
                request.isNotificationEnabled()==null?Boolean.FALSE:request.isNotificationEnabled()));
        if(Boolean.TRUE.equals(request.isNotificationEnabled())){
            notificationService.createNotification(subscription.getUserId(),subscription.getSubscriptionId(),subscription.getNextBillingDate(),request.message(), subscription.getName(),timezone);
        }
        return subscription;
    }

    /********************************************************************************************************************/
    private void validateRequest(String name,Double amount, String currency, BillingCycle billingCycle , String timezone) {
        require(name != null && !name.isBlank(), "Subscription name is required");
        require(amount != null && amount > 0, "Amount must be greater than zero");
        require(currency != null && currency.length() == 3, "Currency must be a valid ISO code");
        require(billingCycle != null, "Billing cycle is required");
        try {
            ZoneId.of(timezone);
        } catch (DateTimeException exception) {
            throw new InvalidSubscriptionRequestException("Invalid timezone: " + timezone);
        }
    }
    private void require(boolean condition, String message) {
        if (!condition) {throw new InvalidSubscriptionRequestException(message);}
    }
    /********************************************************************************************************************/
    @Override
    @Transactional
    public Subscription updateSubscription(Long userId, String timezone, UpdateSubscriptionRequest request) {
        if(request==null){throw new BadRequestException("Request cannot be null");}
        Subscription existingSubs= subscriptionRepository.findByUserIdAndSubscriptionId(userId,request.subscriptionId())
                .orElseThrow(() -> new ResouceNotFoundException("No such subscription exists for id:"+ request.subscriptionId()+" for user:" + userId));
        validateRequest(request.name(),request.amount(),request.currency(),request.billingCycle(),timezone);
        existingSubs.setName(request.name());
        existingSubs.setAmount(request.amount());
        existingSubs.setCategory(request.category());
        existingSubs.setBillingCycle(request.billingCycle());
        existingSubs.setNextBillingDate(autoBillTrackerUtil.convertDateToEpooch(autoBillTrackerUtil.calNextBillingDate(request.billingCycle(),autoBillTrackerUtil.resolveStartDate(request.startDate(),timezone)),timezone));
        existingSubs.setNotes(request.notes());
        existingSubs.setIsNotiEnabled(request.isNotificationEnabled());
        return existingSubs;
    }
    /********************************************************************************************************************/
    @Override
    public void deleteSubscription(Long userId,Long subscriptionId) {
        if (userId <= 0 || subscriptionId<=0) {throw new IllegalArgumentException("Id must be positive...");}
        if (!subscriptionRepository.existsByUserIdAndSubscriptionId(userId,subscriptionId)) {throw new ResouceNotFoundException("No such subscription exists for id:"+ subscriptionId+" for user:" + userId);}
        subscriptionRepository.deleteBySubscriptionId(subscriptionId);
    }

    /********************************************************************************************************************/
    @Override
    public Optional<Subscription> getSubscriptionById(Long userId, Long subscriptionId) {
        if (userId <= 0 || subscriptionId<=0) {throw new IllegalArgumentException("Id must be positive...");}
        return Optional.ofNullable(subscriptionRepository.findByUserIdAndSubscriptionId(userId,subscriptionId))
                .orElseThrow(()-> new ResouceNotFoundException("No such subscription exists for id:"+ subscriptionId+" for user:" + userId));
    }

    /********************************************************************************************************************/
    @Override
    public Page<Subscription> getAllSubscriptions(Long userId, SearchRequest payloadRecord) {
        User user= userRepository.findById(userId).orElseThrow(()-> new ResouceNotFoundException("User not found with id:"+userId));
        Specification<User> specification= specBuilder.build(payloadRecord.filterList(), user.getRole(),userId);
        Pageable pageable= PageRequest.of(payloadRecord.currentPage(),payloadRecord.size(), Sort.by(payloadRecord.direction(),payloadRecord.sortBy()));
        return subscriptionRepository.findAll(specification, pageable);

    }

    @Override
    public List<Subscription> getFilteredSubscriptions(Long userId, String category, String name, String billingCycle, Boolean upcoming, int days) {
        return List.of();
    }

    /********************************************************************************************************************/
    @Override
    public Double getMonthlyCostSummary(Long userId) {
        // Implementation here
        return null;   
    }


}
