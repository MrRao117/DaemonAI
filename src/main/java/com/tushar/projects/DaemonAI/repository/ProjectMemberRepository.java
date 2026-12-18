package com.tushar.projects.DaemonAI.repository;


import com.tushar.projects.DaemonAI.entity.ProjectMember;
import com.tushar.projects.DaemonAI.entity.ProjectMemberId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectMemberRepository extends JpaRepository<ProjectMember, ProjectMemberId> {

    List<ProjectMember> findByIdProjectId(Long projectId);
}
