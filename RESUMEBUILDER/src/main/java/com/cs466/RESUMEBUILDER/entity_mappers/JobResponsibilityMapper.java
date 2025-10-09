package com.cs466.RESUMEBUILDER.entity_mappers;

import com.cs466.RESUMEBUILDER.data_transfer_objects.JobResponsibilityDto;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.Job;
import com.cs466.RESUMEBUILDER.db_tables.JobResponsibility;

public class JobResponsibilityMapper {
    public static JobResponsibility toEntity(JobResponsibilityDto dto, AppUser user, Job job) {
        JobResponsibility responsibility = new JobResponsibility();
        responsibility.setUser(user);
        responsibility.setJob(job);
        responsibility.setDescription(dto.getDescription());
        return responsibility;
    }
}
