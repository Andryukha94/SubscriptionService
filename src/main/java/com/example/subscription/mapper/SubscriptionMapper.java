package com.example.subscription.mapper;

import com.example.subscription.dto.response.SubscriptionResponse;
import com.example.subscription.entity.Subscription;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SubscriptionMapper {

    SubscriptionResponse toResponse(Subscription entity);
}