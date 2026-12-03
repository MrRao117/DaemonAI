package com.tushar.projects.DaemonAI.service;

import com.tushar.projects.DaemonAI.dto.auth.UserProfileResponse;

public interface UserService {
    UserProfileResponse getProfile(Long userId);
}
