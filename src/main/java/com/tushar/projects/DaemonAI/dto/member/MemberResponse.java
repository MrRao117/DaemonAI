package com.tushar.projects.DaemonAI.dto.member;

import com.tushar.projects.DaemonAI.entity.enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(
        Long userId,
        String email,
        String name,
        String avatarUrl,
        ProjectRole role,
        Instant invitedAt
) {
}
