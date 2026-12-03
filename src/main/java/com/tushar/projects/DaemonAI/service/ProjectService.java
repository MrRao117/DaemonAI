package com.tushar.projects.DaemonAI.service;

import com.tushar.projects.DaemonAI.dto.project.ProjectRequest;
import com.tushar.projects.DaemonAI.dto.project.ProjectResponse;
import com.tushar.projects.DaemonAI.dto.project.ProjectSummaryResponse;

import java.util.List;

public interface ProjectService {
    List<ProjectSummaryResponse> getUserProjects(Long userId);

    ProjectResponse getUserProjectById(Long id, Long userId);

    ProjectResponse createProject(ProjectRequest request, Long userId);

    ProjectResponse updateProject(Long id, ProjectRequest request, Long userId);

    void softDelete(Long id, Long userId);
}
