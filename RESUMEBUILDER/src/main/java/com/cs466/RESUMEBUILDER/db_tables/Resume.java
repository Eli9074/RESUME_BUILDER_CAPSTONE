package com.cs466.RESUMEBUILDER.db_tables;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "resumes")
public class Resume {

  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional=false, fetch=FetchType.LAZY)
  @JoinColumn(name="owner_id")
  private AppUser owner;

  @Column(nullable=false)
  private String title;

  @Enumerated(EnumType.STRING)
  @Column(nullable=false)
  private ApplicationType applicationType;

  @Column(nullable=false)
  private Boolean includeCoverLetter = false;

  @Column(nullable=false)
  private String educationList;

  @Column(nullable=false)
  private String jobList;

  @Column(nullable=false)
  private String awardList;

  @Column(nullable=false)
  private String softSkillList;

  @Column(nullable=false)
  private String hardSkillList;

  @Column(nullable=false)
  private String tech_proficiencyList;

  @Column(nullable=false)
  private String certificationList;

  @Column(nullable=false)
  private String projectList;


  private LocalDateTime createdAt = LocalDateTime.now();
  private LocalDateTime updatedAt = LocalDateTime.now();

  @PreUpdate public void touch(){ this.updatedAt = LocalDateTime.now(); }

  public Long getId(){ return id; }
  public AppUser getOwner(){ return owner; }
  public void setOwner(AppUser owner){ this.owner = owner; }
  public String getTitle(){ return title; }
  public void setTitle(String title){ this.title = title; }
  public ApplicationType getApplicationType(){ return applicationType; }
  public void setApplicationType(ApplicationType a){ this.applicationType = a; }
  public Boolean getIncludeCoverLetter(){ return includeCoverLetter; }
  public void setIncludeCoverLetter(Boolean v){ this.includeCoverLetter = v; }
  public LocalDateTime getCreatedAt(){ return createdAt; }
  public LocalDateTime getUpdatedAt(){ return updatedAt; }
}
