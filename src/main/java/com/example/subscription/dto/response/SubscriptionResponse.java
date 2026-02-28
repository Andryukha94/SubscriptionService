package com.example.subscription.dto.response;

import com.example.subscription.entity.SubscriptionType;
import java.time.LocalDateTime;

public record SubscriptionResponse(
        String login,
        SubscriptionType type,
        LocalDateTime expiresAt
) {}
