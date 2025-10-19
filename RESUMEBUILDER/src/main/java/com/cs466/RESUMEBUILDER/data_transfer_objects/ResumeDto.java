package com.cs466.RESUMEBUILDER.data_transfer_objects;

import com.cs466.RESUMEBUILDER.db_tables.ApplicationType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

public class ResumeDto {

    @NotBlank
    private String title;

    @NotNull
    private ApplicationType applicationType;

    private Boolean includeCoverLetter = false;

    // Brand-new items typed on the page
    @Valid
    private List<EducationDto> newEducations     = new ArrayList<>();
    @Valid private List<JobDto>           newJobs           = new ArrayList<>();
    @Valid private List<AwardDto>         newAwards         = new ArrayList<>();
    @Valid private List<SoftSkillDto>     newSoftSkills     = new ArrayList<>();
    @Valid private List<HardSkillDto>     newHardSkills     = new ArrayList<>();
    @Valid private List<TechProficiencyDto> newTechProficiencies = new ArrayList<>();
    @Valid private List<CertificationDto> newCertifications = new ArrayList<>();
    @Valid private List<ProjectDto>       newProjects       = new ArrayList<>();

    // --- getters / setters ---
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public ApplicationType getApplicationType() { return applicationType; }
    public void setApplicationType(ApplicationType applicationType) { this.applicationType = applicationType; }

    public Boolean getIncludeCoverLetter() { return includeCoverLetter; }
    public void setIncludeCoverLetter(Boolean includeCoverLetter) { this.includeCoverLetter = includeCoverLetter; }

    public List<EducationDto> getNewEducations() {
        return newEducations;
    }

    public void setNewEducations(List<EducationDto> newEducations) {
        this.newEducations = newEducations;
    }

    public List<JobDto> getNewJobs() {
        return newJobs;
    }

    public void setNewJobs(List<JobDto> newJobs) {
        this.newJobs = newJobs;
    }

    public List<AwardDto> getNewAwards() {
        return newAwards;
    }

    public void setNewAwards(List<AwardDto> newAwards) {
        this.newAwards = newAwards;
    }

    public List<SoftSkillDto> getNewSoftSkills() {
        return newSoftSkills;
    }

    public void setNewSoftSkills(List<SoftSkillDto> newSoftSkills) {
        this.newSoftSkills = newSoftSkills;
    }

    public List<HardSkillDto> getNewHardSkills() {
        return newHardSkills;
    }

    public void setNewHardSkills(List<HardSkillDto> newHardSkills) {
        this.newHardSkills = newHardSkills;
    }

    public List<TechProficiencyDto> getNewTechProficiencies() {
        return newTechProficiencies;
    }

    public void setNewTechProficiencies(List<TechProficiencyDto> newTechProficiencies) {
        this.newTechProficiencies = newTechProficiencies;
    }

    public List<CertificationDto> getNewCertifications() {
        return newCertifications;
    }

    public void setNewCertifications(List<CertificationDto> newCertifications) {
        this.newCertifications = newCertifications;
    }

    public List<ProjectDto> getNewProjects() {
        return newProjects;
    }

    public void setNewProjects(List<ProjectDto> newProjects) {
        this.newProjects = newProjects;
    }
}

