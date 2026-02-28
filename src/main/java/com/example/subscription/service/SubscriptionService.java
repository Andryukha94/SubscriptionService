package com.example.subscription.service;

import com.example.subscription.entity.Subscription;
import com.example.subscription.entity.SubscriptionType;
import com.example.subscription.exception.SubscriptionNotFoundException;
import com.example.subscription.repository.SubscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository repository;

    public Subscription getByLogin(String login) {
        return repository.findById(login)
                .orElseThrow(() -> new SubscriptionNotFoundException(login));
    }

    @Transactional
    public List<String> downgradeExpiredPaidToFree(LocalDateTime now) {
        List<Subscription> expired = repository
                .findByTypeAndExpiresAtIsNotNullAndExpiresAtLessThanEqual(SubscriptionType.PAID, now);

        for (Subscription s : expired) {
            s.setType(SubscriptionType.FREE);
            s.setExpiresAt(null);
        }

        return expired.stream().map(Subscription::getLogin).toList();
    }
}