package com.cs466.RESUMEBUILDER.db_tables;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "resumes")
public class Resume {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional=false, fetch=FetchType.LAZY)
  @JoinColumn(name="user_id")
  private AppUser user;

  @Column(nullable=false)
  private String title;

  @Enumerated(EnumType.STRING)
  @Column(nullable=false)
  private ApplicationType applicationType;

  @Column(nullable=false)
  private Boolean includeCoverLetter = false;

  @ManyToMany
  @JoinTable(name="resume_education",
          joinColumns=@JoinColumn(name="resume_id"),
          inverseJoinColumns=@JoinColumn(name="education_id"))
  private Set<Education> educations = new LinkedHashSet<>();

  @ManyToMany
  @JoinTable(name="resume_job",
          joinColumns=@JoinColumn(name="resume_id"),
          inverseJoinColumns=@JoinColumn(name="job_id"))
  private Set<Job> jobs = new LinkedHashSet<>();

  @ManyToMany
  @JoinTable(name="resume_award",
          joinColumns=@JoinColumn(name="resume_id"),
          inverseJoinColumns=@JoinColumn(name="award_id"))
  private Set<Award> awards = new LinkedHashSet<>();

  @ManyToMany
  @JoinTable(name="resume_soft_skill",
          joinColumns=@JoinColumn(name="resume_id"),
          inverseJoinColumns=@JoinColumn(name="soft_skill_id"))
  private Set<SoftSkill> softSkills = new LinkedHashSet<>();

  @ManyToMany
  @JoinTable(name="resume_hard_skill",
          joinColumns=@JoinColumn(name="resume_id"),
          inverseJoinColumns=@JoinColumn(name="hard_skill_id"))
  private Set<HardSkill> hardSkills = new LinkedHashSet<>();

  @ManyToMany
  @JoinTable(name="resume_tech_proficiency",
          joinColumns=@JoinColumn(name="resume_id"),
          inverseJoinColumns=@JoinColumn(name="tech_proficiency_id"))
  private Set<TechProficiency> techProficiencies = new LinkedHashSet<>();

  @ManyToMany
  @JoinTable(name="resume_certification",
          joinColumns=@JoinColumn(name="resume_id"),
          inverseJoinColumns=@JoinColumn(name="certification_id"))
  private Set<Certification> certifications = new LinkedHashSet<>();

  @ManyToMany
  @JoinTable(name="resume_project",
          joinColumns=@JoinColumn(name="resume_id"),
          inverseJoinColumns=@JoinColumn(name="project_id"))
  private Set<Project> projects = new LinkedHashSet<>();


  private LocalDateTime createdAt = LocalDateTime.now();
  private LocalDateTime updatedAt = LocalDateTime.now();

  @PreUpdate public void touch(){ this.updatedAt = LocalDateTime.now(); }

  public Long getId(){ return id; }

  public String getTitle(){ return title; }
  public void setTitle(String title){ this.title = title; }
  public ApplicationType getApplicationType(){ return applicationType; }
  public void setApplicationType(ApplicationType a){ this.applicationType = a; }
  public Boolean getIncludeCoverLetter(){ return includeCoverLetter; }
  public void setIncludeCoverLetter(Boolean v){ this.includeCoverLetter = v; }
  public LocalDateTime getCreatedAt(){ return createdAt; }
  public LocalDateTime getUpdatedAt(){ return updatedAt; }

  public AppUser getUser() {
    return user;
  }

  public void setUser(AppUser user) {
    this.user = user;
  }

  public Set<Education> getEducations() {
    return educations;
  }

  public void setEducations(Set<Education> educations) {
    this.educations = educations;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Set<Job> getJobs() {
    return jobs;
  }

  public void setJobs(Set<Job> jobs) {
    this.jobs = jobs;
  }

  public Set<Award> getAwards() {
    return awards;
  }

  public void setAwards(Set<Award> awards) {
    this.awards = awards;
  }

  public Set<SoftSkill> getSoftSkills() {
    return softSkills;
  }

  public void setSoftSkills(Set<SoftSkill> softSkills) {
    this.softSkills = softSkills;
  }

  public Set<HardSkill> getHardSkills() {
    return hardSkills;
  }

  public void setHardSkills(Set<HardSkill> hardSkills) {
    this.hardSkills = hardSkills;
  }

  public Set<TechProficiency> getTechProficiencies() {
    return techProficiencies;
  }

  public void setTechProficiencies(Set<TechProficiency> techProficiencies) {
    this.techProficiencies = techProficiencies;
  }

  public Set<Certification> getCertifications() {
    return certifications;
  }

  public void setCertifications(Set<Certification> certifications) {
    this.certifications = certifications;
  }

  public Set<Project> getProjects() {
    return projects;
  }

  public void setProjects(Set<Project> projects) {
    this.projects = projects;
  }

  public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
  }

  public void setUpdatedAt(LocalDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }
}
