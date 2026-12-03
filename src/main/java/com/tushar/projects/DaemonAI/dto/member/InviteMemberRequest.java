package com.tushar.projects.DaemonAI.dto.member;

import com.tushar.projects.DaemonAI.entity.enums.ProjectRole;

public record InviteMemberRequest(
        String email,
        ProjectRole role
) {
}
