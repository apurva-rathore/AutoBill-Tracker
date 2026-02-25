package com.autobilltracker.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.autobilltracker.enums.BillingCycle;

@Entity
@Table(name = "subscriptions")
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "subscription_id")
    private Long subscriptionId;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "category", length = 255)
    private String category;

    @Column(name = "amount")
    private Double amount;

    @Column(name = "currency", length = 10)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(name = "billing_cycle")
    private BillingCycle billingCycle;

    @Column(name = "next_billing_date")
    private Long nextBillingDate;

    @Column(name = "notes")
    private String notes;

    @Column(name = "created_at")
    private Long createdAt;

    @Column(name = "updated_at")
    private Long updatedAt;

    @Column(name= "is_noti_enabled")
    private Boolean isNotiEnabled;

    public Subscription() {
    }

    public Subscription(Long userId, String name, String category, String currency, Double amount, BillingCycle billingCycle, Long nextBillingDate, String notes, Long createdAt, Long updatedAt,Boolean isNotiEnabled) {
        this.userId = userId;
        this.name = name;
        this.category = category;
        this.currency = currency;
        this.amount = amount;
        this.billingCycle = billingCycle;
        this.nextBillingDate = nextBillingDate;
        this.notes = notes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.isNotiEnabled=isNotiEnabled;
    }

    public Long getSubscriptionId() {
        return subscriptionId;
    }

    public void setSubscriptionId(Long subscriptionId) {
        this.subscriptionId = subscriptionId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public BillingCycle getBillingCycle() {
        return billingCycle;
    }

    public void setBillingCycle(BillingCycle billingCycle) {
        this.billingCycle = billingCycle;
    }

    public Long getNextBillingDate() {
        return nextBillingDate;
    }

    public void setNextBillingDate(Long nextBillingDate) {
        this.nextBillingDate = nextBillingDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }

    public Long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
    }


    public Long getUserId(){
        return userId;
    }
    public void setUserId(Long userId){
        this.userId=userId;
    }

    public Boolean getIsNotiEnabled(){
        return isNotiEnabled;
    }

    public  void setIsNotiEnabled(Boolean isNotiEnabled){
        this.isNotiEnabled=isNotiEnabled;
    }

}

