package com.example.subscription.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.kafka")
public record KafkaProps(
        String subscriptionInvalidateTopic
) {}