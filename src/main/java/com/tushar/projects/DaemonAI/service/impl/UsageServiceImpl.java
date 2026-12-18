package com.tushar.projects.DaemonAI.service.impl;

import com.tushar.projects.DaemonAI.dto.subscription.PlanLimitsResponse;
import com.tushar.projects.DaemonAI.dto.subscription.UsageTodayResponse;
import com.tushar.projects.DaemonAI.service.UsageService;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public UsageTodayResponse getTodayUsageOfUser(Long userId) {
        return null;
    }

    @Override
    public PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId) {
        return null;
    }
}
