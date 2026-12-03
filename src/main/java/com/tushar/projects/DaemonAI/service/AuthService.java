package com.tushar.projects.DaemonAI.service;

import com.tushar.projects.DaemonAI.dto.auth.AuthResponse;
import com.tushar.projects.DaemonAI.dto.auth.LoginRequest;
import com.tushar.projects.DaemonAI.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
