package com.cs466.RESUMEBUILDER.db_tables;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "app_users")
public class AppUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column
    private String firstName;

    @Column
    private String lastName;

    @Column(unique = true)
    private String email;

    @Column
    private String phoneNumber;

    @Column
    private String linkedInLink;

    @Column
    private String githubLink;

    @Column
    private String pronouns;

    @Column
    private boolean enabled = true;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();

    // ===== Default resume data for this user =====

    @ManyToMany
    @JoinTable(
            name = "user_education",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "education_id")
    )
    private Set<Education> defaultEducations = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "user_job",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "job_id")
    )
    private Set<Job> defaultJobs = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "user_award",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "award_id")
    )
    private Set<Award> defaultAwards = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "user_soft_skill",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "soft_skill_id")
    )
    private Set<SoftSkill> defaultSoftSkills = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "user_hard_skill",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "hard_skill_id")
    )
    private Set<HardSkill> defaultHardSkills = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "user_tech_proficiency",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "tech_proficiency_id")
    )
    private Set<TechProficiency> defaultTechProficiencies = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "user_certification",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "certification_id")
    )
    private Set<Certification> defaultCertifications = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "user_project",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "project_id")
    )
    private Set<Project> defaultProjects = new HashSet<>();

    public void addDefaultEducation(Education education) {
        this.defaultEducations.add(education);
    }

    public void removeDefaultEducation(Education education) {
        this.defaultEducations.remove(education);
    }

    public void addDefaultJob(Job job) {
        this.defaultJobs.add(job);
    }

    public void removeDefaultJob(Job job) {
        this.defaultJobs.remove(job);
    }

    public void addDefaultAward(Award award) {
        this.defaultAwards.add(award);
    }

    public void removeDefaultAward(Award award) {
        this.defaultAwards.remove(award);
    }

    public void addDefaultSoftSkill(SoftSkill skill) {
        this.defaultSoftSkills.add(skill);
    }

    public void removeDefaultSoftSkill(SoftSkill skill) {
        this.defaultSoftSkills.remove(skill);
    }

    public void addDefaultHardSkill(HardSkill skill) {
        this.defaultHardSkills.add(skill);
    }

    public void removeDefaultHardSkill(HardSkill skill) {
        this.defaultHardSkills.remove(skill);
    }

    public void addDefaultTechProficiency(TechProficiency tech) {
        this.defaultTechProficiencies.add(tech);
    }

    public void removeDefaultTechProficiency(TechProficiency tech) {
        this.defaultTechProficiencies.remove(tech);
    }

    public void addDefaultCertification(Certification cert) {
        this.defaultCertifications.add(cert);
    }

    public void removeDefaultCertification(Certification cert) {
        this.defaultCertifications.remove(cert);
    }

    public void addDefaultProject(Project project) {
        this.defaultProjects.add(project);
    }

    public void removeDefaultProject(Project project) {
        this.defaultProjects.remove(project);
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getLinkedInLink() {
        return linkedInLink;
    }

    public void setLinkedInLink(String linkedInLink) {
        this.linkedInLink = linkedInLink;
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

    public String getGithubLink() {
        return githubLink;
    }

    public void setGithubLink(String githubLink) {
        this.githubLink = githubLink;
    }

    public String getPronouns() {
        return pronouns;
    }

    public void setPronouns(String pronouns) {
        this.pronouns = pronouns;
    }

    public Set<Education> getDefaultEducations() {
        return defaultEducations;
    }

    public void setDefaultEducations(Set<Education> defaultEducations) {
        this.defaultEducations = defaultEducations;
    }

    public Set<Job> getDefaultJobs() {
        return defaultJobs;
    }

    public void setDefaultJobs(Set<Job> defaultJobs) {
        this.defaultJobs = defaultJobs;
    }

    public Set<Award> getDefaultAwards() {
        return defaultAwards;
    }

    public void setDefaultAwards(Set<Award> defaultAwards) {
        this.defaultAwards = defaultAwards;
    }

    public Set<TechProficiency> getDefaultTechProficiencies() {
        return defaultTechProficiencies;
    }

    public void setDefaultTechProficiencies(Set<TechProficiency> defaultTechProficiencies) {
        this.defaultTechProficiencies = defaultTechProficiencies;
    }

    public Set<HardSkill> getDefaultHardSkills() {
        return defaultHardSkills;
    }

    public void setDefaultHardSkills(Set<HardSkill> defaultHardSkills) {
        this.defaultHardSkills = defaultHardSkills;
    }

    public Set<SoftSkill> getDefaultSoftSkills() {
        return defaultSoftSkills;
    }

    public void setDefaultSoftSkills(Set<SoftSkill> defaultSoftSkills) {
        this.defaultSoftSkills = defaultSoftSkills;
    }

    public Set<Certification> getDefaultCertifications() {
        return defaultCertifications;
    }

    public void setDefaultCertifications(Set<Certification> defaultCertifications) {
        this.defaultCertifications = defaultCertifications;
    }

    public Set<Project> getDefaultProjects() {
        return defaultProjects;
    }

    public void setDefaultProjects(Set<Project> defaultProjects) {
        this.defaultProjects = defaultProjects;
    }

    public String getFullName() {
        String f = firstName != null ? firstName : "";
        String l = lastName != null ? lastName : "";
        String fullName = (f + " " + l).trim();
        return fullName.isEmpty() ? username : fullName; // fallback to username if both are empty
    }
}
