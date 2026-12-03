package com.tushar.projects.DaemonAI.service;

import com.tushar.projects.DaemonAI.dto.subscription.CheckoutRequest;
import com.tushar.projects.DaemonAI.dto.subscription.CheckoutResponse;
import com.tushar.projects.DaemonAI.dto.subscription.PortalResponse;
import com.tushar.projects.DaemonAI.dto.subscription.SubscriptionResponse;

public interface SubscriptionService {
    SubscriptionResponse getMySubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
