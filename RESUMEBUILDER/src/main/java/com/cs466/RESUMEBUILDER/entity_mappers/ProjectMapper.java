package com.cs466.RESUMEBUILDER.entity_mappers;

import com.cs466.RESUMEBUILDER.data_transfer_objects.ProjectDto;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.Project;

public class ProjectMapper {
    public static Project toEntity(ProjectDto dto, AppUser user) {
        Project p = new Project();
        p.setUser(user);
        p.setProjectName(dto.getProjectName());
        p.setDescription(dto.getDescription());
        p.setContribution(dto.getContribution());
        p.setProjectLink(dto.getProjectLink());
        return p;
    }

    public static ProjectDto toDto(Project project) {
        if (project == null) return null;

        ProjectDto dto = new ProjectDto();
        dto.setProjectName(project.getProjectName());
        dto.setDescription(project.getDescription());
        dto.setContribution(project.getContribution());
        dto.setProjectLink(project.getProjectLink());
        return dto;
    }
}
