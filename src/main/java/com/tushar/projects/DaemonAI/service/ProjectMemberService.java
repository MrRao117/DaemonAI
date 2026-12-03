package com.tushar.projects.DaemonAI.service;

import com.tushar.projects.DaemonAI.dto.member.InviteMemberRequest;
import com.tushar.projects.DaemonAI.dto.member.MemberResponse;
import com.tushar.projects.DaemonAI.dto.member.UpdateMemberRoleRequest;
import com.tushar.projects.DaemonAI.entity.ProjectMember;

import java.util.List;

public interface ProjectMemberService {
    List<ProjectMember> getProjectMembers(Long projectId, Long userId);

    MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId);

    MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request, Long userId);

    MemberResponse deleteProjectMember(Long projectId, Long memberId, Long userId);
}
