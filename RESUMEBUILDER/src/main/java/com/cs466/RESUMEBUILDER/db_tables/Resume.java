package com.cs466.RESUMEBUILDER.db_tables;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name = "resumes")
public class Resume {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional = false, fetch = FetchType.LAZY)
  @JoinColumn(name = "owner_id")
  private AppUser owner;

  @Column(nullable = false) private String title;
  @Enumerated(EnumType.STRING) @Column(nullable = false)
  private ApplicationType applicationType;
  @Column(nullable = false) private Boolean includeCoverLetter = false;

  private LocalDateTime createdAt = LocalDateTime.now();
  private LocalDateTime updatedAt = LocalDateTime.now();
  @PreUpdate public void touch(){ this.updatedAt = LocalDateTime.now(); }

  // getters/setters 省略也行（IDE 自动生成）
}
