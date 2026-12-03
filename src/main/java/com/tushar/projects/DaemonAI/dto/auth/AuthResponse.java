package com.tushar.projects.DaemonAI.dto.auth;

public record AuthResponse(
        String token,
        UserProfileResponse user
) {

}
