package com.tushar.projects.DaemonAI.service;

import com.tushar.projects.DaemonAI.dto.subscription.PlanLimitsResponse;
import com.tushar.projects.DaemonAI.dto.subscription.UsageTodayResponse;

public interface UsageService {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
