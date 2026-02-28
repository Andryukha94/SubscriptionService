package com.example.subscription.job;

import com.example.subscription.messaging.kafka.SubscriptionProducer;
import com.example.subscription.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class SubscriptionExpirationJob {

    private final SubscriptionService service;
    private final SubscriptionProducer producer;

    @Scheduled(cron = "${app.subscription.scheduler.expiration-cron}")
    public void check() {

        List<String> downgraded =
                service.downgradeExpiredPaidToFree(LocalDateTime.now());

        if (downgraded.isEmpty()) {
            return;
        }

        downgraded.forEach(producer::sendInvalidation);
    }
}