package com.tushar.projects.DaemonAI.service.impl;

import com.tushar.projects.DaemonAI.dto.subscription.CheckoutRequest;
import com.tushar.projects.DaemonAI.dto.subscription.CheckoutResponse;
import com.tushar.projects.DaemonAI.dto.subscription.PortalResponse;
import com.tushar.projects.DaemonAI.dto.subscription.SubscriptionResponse;
import com.tushar.projects.DaemonAI.service.SubscriptionService;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public SubscriptionResponse getMySubscription(Long userId) {
        return null;
    }

    @Override
    public CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId) {
        return null;
    }

    @Override
    public PortalResponse openCustomerPortal(Long userId) {
        return null;
    }
}
