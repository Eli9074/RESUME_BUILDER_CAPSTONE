package com.cs466.RESUMEBUILDER.data_transfer_objects;

import java.util.ArrayList;
import java.util.List;

public class UserInfoDto {

    private String firstName;
    private String lastName;
    private String pronouns;
    private String linkedin;
    private String github;
    private String phoneNumber;


    private List<EducationDto> educations = new ArrayList<>();
    private List<JobDto> jobs = new ArrayList<>();
    private List<AwardDto> awards = new ArrayList<>();
    private List<CertificationDto> certifications = new ArrayList<>();
    private List<HardSkillDto> hardSkills = new ArrayList<>();
    private List<SoftSkillDto> softSkills = new ArrayList<>();
    private List<ProjectDto> projects = new ArrayList<>();
    private List<TechProficiencyDto> techProficiencies = new ArrayList<>();

    public List<EducationDto> getEducations() {
        return educations;
    }

    public void setEducations(List<EducationDto> educations) {
        this.educations = educations;
    }

    public List<JobDto> getJobs() {
        return jobs;
    }

    public void setJobs(List<JobDto> jobs) {
        this.jobs = jobs;
    }

    public List<AwardDto> getAwards() {
        return awards;
    }

    public void setAwards(List<AwardDto> awards) {
        this.awards = awards;
    }

    public List<CertificationDto> getCertifications() {
        return certifications;
    }

    public void setCertifications(List<CertificationDto> certifications) {
        this.certifications = certifications;
    }

    public List<HardSkillDto> getHardSkills() {
        return hardSkills;
    }

    public void setHardSkills(List<HardSkillDto> hardSkills) {
        this.hardSkills = hardSkills;
    }

    public List<SoftSkillDto> getSoftSkills() {
        return softSkills;
    }

    public void setSoftSkills(List<SoftSkillDto> softSkills) {
        this.softSkills = softSkills;
    }

    public List<ProjectDto> getProjects() {
        return projects;
    }

    public void setProjects(List<ProjectDto> projects) {
        this.projects = projects;
    }

    public List<TechProficiencyDto> getTechProficiencies() {
        return techProficiencies;
    }

    public void setTechProficiencies(List<TechProficiencyDto> techProficiencies) {
        this.techProficiencies = techProficiencies;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPronouns() {
        return pronouns;
    }

    public void setPronouns(String pronouns) {
        this.pronouns = pronouns;
    }

    public String getLinkedin() {
        return linkedin;
    }

    public void setLinkedin(String linkedin) {
        this.linkedin = linkedin;
    }

    public String getGithub() {
        return github;
    }

    public void setGithub(String github) {
        this.github = github;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
