package com.tushar.projects.DaemonAI.service.impl;

import com.tushar.projects.DaemonAI.dto.auth.UserProfileResponse;
import com.tushar.projects.DaemonAI.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Override
    public UserProfileResponse getProfile(Long userId) {
        return null;
    }
}
