package com.tushar.projects.DaemonAI.dto.member;

import com.tushar.projects.DaemonAI.entity.enums.ProjectRole;

public record UpdateMemberRoleRequest(
        ProjectRole role
) {
}
