package com.tushar.projects.DaemonAI.dto.member;

import com.tushar.projects.DaemonAI.entity.enums.ProjectRole;
import jakarta.validation.constraints.NotNull;

public record UpdateMemberRoleRequest(
        @NotNull ProjectRole role
) {
}
