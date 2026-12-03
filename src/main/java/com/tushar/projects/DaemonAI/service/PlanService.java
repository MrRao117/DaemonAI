package com.tushar.projects.DaemonAI.service;

import com.tushar.projects.DaemonAI.dto.subscription.PlanResponse;

import java.util.List;

public interface PlanService {
    List<PlanResponse> getAllActivePlans();
}
