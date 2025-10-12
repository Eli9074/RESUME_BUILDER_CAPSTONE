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
}
