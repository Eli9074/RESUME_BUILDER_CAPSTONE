package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.data_transfer_objects.EducationDto;
import com.cs466.RESUMEBUILDER.data_transfer_objects.ResumeDto;
import com.cs466.RESUMEBUILDER.db_tables.*;
import com.cs466.RESUMEBUILDER.entity_mappers.*;
import com.cs466.RESUMEBUILDER.repositories.*;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ResumeService {

  private final AppUserRepository appUserRepository;
  private final ResumeRepository resumeRepository;
  private final AwardRepository awardRepository;
  private final CertificationRepository certificationRepository;
  private final EducationRepository educationRepository;
  private final TechProficiencyRepository techProficiencyRepository;
  private final HardSkillRepository hardSkillRepository;
  private final SoftSkillRepository softSkillRepository;
  private final ProjectRepository projectRepository;
  private final JobRepository jobRepository;



  public ResumeService(
          AppUserRepository appUserRepository,
          ResumeRepository resumeRepository,
          AwardRepository awardRepository,
          CertificationRepository certificationRepository,
          EducationRepository educationRepository,
          TechProficiencyRepository techProficiencyRepository,
          HardSkillRepository hardSkillRepository,
          SoftSkillRepository softSkillRepository,
          ProjectRepository projectRepository,
          JobRepository jobRepository
  ) {
    this.appUserRepository = appUserRepository;
    this.resumeRepository = resumeRepository;
    this.awardRepository = awardRepository;
    this.certificationRepository = certificationRepository;
    this.educationRepository = educationRepository;
    this.techProficiencyRepository = techProficiencyRepository;
    this.hardSkillRepository = hardSkillRepository;
    this.softSkillRepository = softSkillRepository;
    this.projectRepository = projectRepository;
    this.jobRepository = jobRepository;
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
    dto.getNewEducations().forEach(eDto -> resume.addEducation(this.replaceEducationIfExisting(eDto, user)));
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

  //Replace all of these but putting these methods in the separate services
  public Education replaceEducationIfExisting(EducationDto eDto, AppUser user){
    Education educationProbe = EducationMapper.toEntity(eDto, user);
    educationProbe.setId(null);

    Example<Education> example = Example.of(educationProbe); // match on all other fields
    //This is creating a fake entity from the dto, checking if there are any matching entities and if there are it uses that one.
    System.out.println("is this getting hit?");
    return educationRepository.findOne(example)
              .orElse(educationProbe);
  }

}
