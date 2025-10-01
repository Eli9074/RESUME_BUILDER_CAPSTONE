package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.data_transfer_objects.ResumeDto;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.Resume;
import com.cs466.RESUMEBUILDER.repositories.AppUserRepository;
import com.cs466.RESUMEBUILDER.repositories.ResumeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ResumeService {

  private final ResumeRepository resumeRepo;
  private final AppUserRepository userRepo;

  public ResumeService(ResumeRepository resumeRepo, AppUserRepository userRepo) {
    this.resumeRepo = resumeRepo;
    this.userRepo = userRepo;
  }

  @Transactional
  public Long create(String username, ResumeDto dto) {
    AppUser owner = userRepo.findUserByUsername(username)
        .orElseThrow(() -> new IllegalArgumentException("User not found: " + username));

    Resume r = new Resume();
    r.setOwner(owner);
    r.setTitle(dto.getTitle());
    r.setApplicationType(dto.getApplicationType());
    r.setIncludeCoverLetter(Boolean.TRUE.equals(dto.getIncludeCoverLetter()));

    return resumeRepo.save(r).getId();
  }

  @Transactional(readOnly = true)
  public List<Resume> listMine(String username) {
    return resumeRepo.findByOwner_Username(username);
  }
}
