package com.example.subscription.repository;

import com.example.subscription.entity.Subscription;
import com.example.subscription.entity.SubscriptionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SubscriptionRepository extends JpaRepository<Subscription, String> {

    List<Subscription> findByTypeAndExpiresAtIsNotNullAndExpiresAtLessThanEqual(
            SubscriptionType type,
            LocalDateTime now
    );
}