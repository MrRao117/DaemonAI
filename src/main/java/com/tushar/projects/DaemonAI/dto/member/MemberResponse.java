package com.tushar.projects.DaemonAI.dto.member;

import com.tushar.projects.DaemonAI.entity.enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(
        Long userId,
        String username,
        String name,
        ProjectRole projectRole,
        Instant invitedAt
) {
}
