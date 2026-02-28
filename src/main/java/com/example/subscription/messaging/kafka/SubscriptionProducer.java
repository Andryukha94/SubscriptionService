package com.example.subscription.messaging.kafka;

import com.example.subscription.properties.KafkaProps;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SubscriptionProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final KafkaProps props;

    public void sendInvalidation(String login) {
        kafkaTemplate.send(props.subscriptionInvalidateTopic(), login);
    }
}