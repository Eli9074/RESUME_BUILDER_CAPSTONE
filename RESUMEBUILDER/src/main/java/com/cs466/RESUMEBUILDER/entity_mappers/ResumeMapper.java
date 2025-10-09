package com.cs466.RESUMEBUILDER.entity_mappers;

import com.cs466.RESUMEBUILDER.data_transfer_objects.ResumeDto;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.Award;
import com.cs466.RESUMEBUILDER.db_tables.Certification;
import com.cs466.RESUMEBUILDER.db_tables.Education;
import com.cs466.RESUMEBUILDER.db_tables.HardSkill;
import com.cs466.RESUMEBUILDER.db_tables.Job;
import com.cs466.RESUMEBUILDER.db_tables.Project;
import com.cs466.RESUMEBUILDER.db_tables.Resume;
import com.cs466.RESUMEBUILDER.db_tables.SoftSkill;
import com.cs466.RESUMEBUILDER.db_tables.TechProficiency;

import java.util.Collection;

public class ResumeMapper {
    public static Resume toEntity(
            ResumeDto dto,
            AppUser user,
            Collection<Education> educations,
            Collection<Job> jobs,
            Collection<Award> awards,
            Collection<SoftSkill> softSkills,
            Collection<HardSkill> hardSkills,
            Collection<TechProficiency> techProficiencies,
            Collection<Certification> certifications,
            Collection<Project> projects
    ) {
        Resume resume = new Resume();
        resume.setUser(user);
        resume.setTitle(dto.getTitle());
        resume.setApplicationType(dto.getApplicationType());
        resume.setIncludeCoverLetter(dto.getIncludeCoverLetter());

        resume.getEducations().addAll(educations);
        resume.getJobs().addAll(jobs);
        resume.getAwards().addAll(awards);
        resume.getSoftSkills().addAll(softSkills);
        resume.getHardSkills().addAll(hardSkills);
        resume.getTechProficiencies().addAll(techProficiencies);
        resume.getCertifications().addAll(certifications);
        resume.getProjects().addAll(projects);

        return resume;
    }
}
