package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.data_transfer_objects.ResumeDto;
import com.cs466.RESUMEBUILDER.db_tables.*;
import com.cs466.RESUMEBUILDER.entity_mappers.*;
import com.cs466.RESUMEBUILDER.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ResumeService {

  private final AppUserRepository appUserRepository;
  private final ResumeRepository resumeRepository;


    public ResumeService(AppUserRepository appUserRepository,
                       ResumeRepository resumeRepository) {
    this.appUserRepository = appUserRepository;
    this.resumeRepository = resumeRepository;
    }

  @Transactional
  public void save(String username, ResumeDto dto) {
    AppUser user = appUserRepository.findUserByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));

    Resume resume = new Resume();
    resume.setUser(user);
    resume.setTitle(dto.getTitle());
    resume.setApplicationType(dto.getApplicationType());
    resume.setIncludeCoverLetter(dto.getIncludeCoverLetter());

    // Example: mapping each list of DTOs to entities
    dto.getNewEducations().forEach(eDto -> resume.addEducation(EducationMapper.toEntity(eDto, user)));
    dto.getNewAwards().forEach(aDto -> resume.addAward(AwardMapper.toEntity(aDto, user)));
    dto.getNewHardSkills().forEach(hDto -> resume.addHardSkill(HardSkillMapper.toEntity(hDto, user)));
    dto.getNewSoftSkills().forEach(sDto -> resume.addSoftSkill(SoftSkillMapper.toEntity(sDto, user)));
    dto.getNewTechProficiencies().forEach(tDto -> resume.addTechProficiency(TechProficiencyMapper.toEntity(tDto, user)));
    dto.getNewCertifications().forEach(cDto -> resume.addCertification(CertificationMapper.toEntity(cDto, user)));
    dto.getNewProjects().forEach(pDto -> resume.addProject(ProjectMapper.toEntity(pDto, user)));
    dto.getNewJobs().forEach(jobDto -> resume.addJob(JobMapper.toEntity(jobDto, user)));

    resumeRepository.save(resume);
  }


  @Transactional(readOnly = true)
  public List<Resume> findResumeByUsername(String username) {
    return resumeRepository.findByUser_Username(username);
  }
}
