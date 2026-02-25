package com.autobilltracker.repository;

import com.autobilltracker.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import com.autobilltracker.entities.Subscription;

import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long>{

    public Optional<Subscription> findByUserIdAndSubscriptionId(Long userId, Long subscriptionId);
    public Boolean existsByUserIdAndSubscriptionId(Long userId, Long subscriptionId);
    public void deleteBySubscriptionId(Long subscriptionId);
    Page<Subscription> findAll(Specification<User> specification, Pageable pageable);
}
    
