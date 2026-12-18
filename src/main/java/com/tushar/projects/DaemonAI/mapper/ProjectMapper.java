package com.tushar.projects.DaemonAI.mapper;

import com.tushar.projects.DaemonAI.dto.project.ProjectResponse;
import com.tushar.projects.DaemonAI.dto.project.ProjectSummaryResponse;
import com.tushar.projects.DaemonAI.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toProjectResponse(Project project);

    ProjectSummaryResponse toProjectSummaryResponse(Project project);

    List<ProjectSummaryResponse> toListOfProjectSummaryResponse(List<Project> projects);
}
