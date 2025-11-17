package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.data_transfer_objects.*;
import com.cs466.RESUMEBUILDER.db_tables.*;
import com.cs466.RESUMEBUILDER.entity_mappers.*;
import com.cs466.RESUMEBUILDER.repositories.*;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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

  public ResumeDto createResumeFromUserDefaults(AppUser user) {
    ResumeDto dto = new ResumeDto();

    // Education
    List<EducationDto> educations = user.getDefaultEducations() != null && !user.getDefaultEducations().isEmpty()
            ? user.getDefaultEducations().stream()
            .map(EducationMapper::toDto)
            .collect(Collectors.toCollection(ArrayList::new))
            : new ArrayList<>();
    if (educations.isEmpty()) educations.add(new EducationDto()); // ensure at least one blank for Thymeleaf
    dto.setNewEducations(educations);

    // Jobs
    List<JobDto> jobs = user.getDefaultJobs() != null && !user.getDefaultJobs().isEmpty()
            ? user.getDefaultJobs().stream()
            .map(JobMapper::toDto)
            .collect(Collectors.toCollection(ArrayList::new))
            : new ArrayList<>();
    if (jobs.isEmpty()) {
      JobDto job = new JobDto();
      job.getResponsibilities().add(new JobResponsibilityDto());
      jobs.add(job);
    }
    dto.setNewJobs(jobs);

    // Awards
    List<AwardDto> awards = user.getDefaultAwards() != null && !user.getDefaultAwards().isEmpty()
            ? user.getDefaultAwards().stream()
            .map(AwardMapper::toDto)
            .collect(Collectors.toCollection(ArrayList::new))
            : new ArrayList<>();
    if (awards.isEmpty()) awards.add(new AwardDto());
    dto.setNewAwards(awards);

    // Soft Skills
    List<SoftSkillDto> softSkills = user.getDefaultSoftSkills() != null && !user.getDefaultSoftSkills().isEmpty()
            ? user.getDefaultSoftSkills().stream()
            .map(SoftSkillMapper::toDto)
            .collect(Collectors.toCollection(ArrayList::new))
            : new ArrayList<>();
    if (softSkills.isEmpty()) softSkills.add(new SoftSkillDto());
    dto.setNewSoftSkills(softSkills);

    // Hard Skills
    List<HardSkillDto> hardSkills = user.getDefaultHardSkills() != null && !user.getDefaultHardSkills().isEmpty()
            ? user.getDefaultHardSkills().stream()
            .map(HardSkillMapper::toDto)
            .collect(Collectors.toCollection(ArrayList::new))
            : new ArrayList<>();
    if (hardSkills.isEmpty()) hardSkills.add(new HardSkillDto());
    dto.setNewHardSkills(hardSkills);

    // Tech Proficiencies
    List<TechProficiencyDto> techs = user.getDefaultTechProficiencies() != null && !user.getDefaultTechProficiencies().isEmpty()
            ? user.getDefaultTechProficiencies().stream()
            .map(TechProficiencyMapper::toDto)
            .collect(Collectors.toCollection(ArrayList::new))
            : new ArrayList<>();
    if (techs.isEmpty()) techs.add(new TechProficiencyDto());
    dto.setNewTechProficiencies(techs);

    // Certifications
    List<CertificationDto> certs = user.getDefaultCertifications() != null && !user.getDefaultCertifications().isEmpty()
            ? user.getDefaultCertifications().stream()
            .map(CertificationMapper::toDto)
            .collect(Collectors.toCollection(ArrayList::new))
            : new ArrayList<>();
    if (certs.isEmpty()) certs.add(new CertificationDto());
    dto.setNewCertifications(certs);

    // Projects
    List<ProjectDto> projects = user.getDefaultProjects() != null && !user.getDefaultProjects().isEmpty()
            ? user.getDefaultProjects().stream()
            .map(ProjectMapper::toDto)
            .collect(Collectors.toCollection(ArrayList::new))
            : new ArrayList<>();
    if (projects.isEmpty()) projects.add(new ProjectDto());
    dto.setNewProjects(projects);

    return dto;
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
