package com.tushar.projects.DaemonAI.dto.auth;

public record SignupRequest(
        String email,
        String name,
        String password
) {
}
