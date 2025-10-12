package com.cs466.RESUMEBUILDER.entity_mappers;

import com.cs466.RESUMEBUILDER.data_transfer_objects.JobDto;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.Job;
import com.cs466.RESUMEBUILDER.db_tables.JobResponsibility;

import java.util.List;
import java.util.stream.Collectors;

public class JobMapper {
    public static Job toEntity(JobDto dto, AppUser user) {
        Job job = new Job();
        job.setUser(user);
        job.setCompanyName(dto.getCompanyName());
        job.setJobTitle(dto.getJobTitle());
        job.setStartDate(dto.getStartDate());
        job.setEndDate(dto.getEndDate());
        job.setJobDescription(dto.getJobDescription());
        job.setRemote(dto.getRemote());
        job.setIndustry(dto.getIndustry());
        job.setLocation(dto.getLocation());

        // Map responsibilities using JobResponsibilityMapper
        dto.getResponsibilities().forEach(r -> {
            JobResponsibility responsibility = JobResponsibilityMapper.toEntity(r, user, job);
            job.addResponsibility(responsibility); // ensures both sides are linked
        });

        return job;
    }
}
