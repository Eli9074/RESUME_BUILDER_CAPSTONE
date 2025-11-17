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

    public static JobDto toDto(Job job) {
        if (job == null) return null;

        JobDto dto = new JobDto();
        dto.setCompanyName(job.getCompanyName());
        dto.setJobTitle(job.getJobTitle());
        dto.setStartDate(job.getStartDate());
        dto.setEndDate(job.getEndDate());
        dto.setJobDescription(job.getJobDescription());
        dto.setRemote(job.getRemote());
        dto.setIndustry(job.getIndustry());
        dto.setLocation(job.getLocation());

        // Map responsibilities
        if (job.getResponsibilities() != null) {
            dto.setResponsibilities(
                    job.getResponsibilities().stream()
                            .map(JobResponsibilityMapper::toDto)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }
}
