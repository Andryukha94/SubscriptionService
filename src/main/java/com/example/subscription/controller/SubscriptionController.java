package com.example.subscription.controller;

import com.example.subscription.dto.response.SubscriptionResponse;
import com.example.subscription.mapper.SubscriptionMapper;
import com.example.subscription.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService service;
    private final SubscriptionMapper mapper;   // ← добавить

    @GetMapping("/{login}")
    public SubscriptionResponse get(@PathVariable String login) {
        return mapper.toResponse(service.getByLogin(login));
    }
}