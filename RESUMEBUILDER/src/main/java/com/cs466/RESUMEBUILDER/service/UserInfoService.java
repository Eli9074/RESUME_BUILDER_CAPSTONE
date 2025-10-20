package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.data_transfer_objects.UserInfoDto;
import com.cs466.RESUMEBUILDER.db_tables.*;
import com.cs466.RESUMEBUILDER.entity_mappers.*;
import com.cs466.RESUMEBUILDER.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserInfoService {

    private final AppUserRepository appUserRepository;
    private final EducationRepository educationRepository;
    private final JobRepository jobRepository;
    private final AwardRepository awardRepository;
    private final SoftSkillRepository softSkillRepository;
    private final HardSkillRepository hardSkillRepository;
    private final TechProficiencyRepository techProficiencyRepository;
    private final CertificationRepository certificationRepository;
    private final ProjectRepository projectRepository;

    public UserInfoService(AppUserRepository appUserRepository,
                           EducationRepository educationRepository,
                           JobRepository jobRepository,
                           AwardRepository awardRepository,
                           SoftSkillRepository softSkillRepository,
                           HardSkillRepository hardSkillRepository,
                           TechProficiencyRepository techProficiencyRepository,
                           CertificationRepository certificationRepository,
                           ProjectRepository projectRepository) {
        this.appUserRepository = appUserRepository;
        this.educationRepository = educationRepository;
        this.jobRepository = jobRepository;
        this.awardRepository = awardRepository;
        this.softSkillRepository = softSkillRepository;
        this.hardSkillRepository = hardSkillRepository;
        this.techProficiencyRepository = techProficiencyRepository;
        this.certificationRepository = certificationRepository;
        this.projectRepository = projectRepository;
    }

    @Transactional
    public void save(String username, UserInfoDto dto) {
        AppUser user = appUserRepository.findUserByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // ===== Save each entity explicitly and attach to user =====

        dto.getEducations().forEach(eDto -> {
            Education education = EducationMapper.toEntity(eDto, user);
            educationRepository.save(education);
            user.addDefaultEducation(education);
        });

        dto.getJobs().forEach(jDto -> {
            Job job = JobMapper.toEntity(jDto, user);
            jobRepository.save(job);
            user.addDefaultJob(job);
        });

        dto.getAwards().forEach(aDto -> {
            Award award = AwardMapper.toEntity(aDto, user);
            awardRepository.save(award);
            user.addDefaultAward(award);
        });

        dto.getSoftSkills().forEach(sDto -> {
            SoftSkill skill = SoftSkillMapper.toEntity(sDto, user);
            softSkillRepository.save(skill);
            user.addDefaultSoftSkill(skill);
        });

        dto.getHardSkills().forEach(hDto -> {
            HardSkill skill = HardSkillMapper.toEntity(hDto, user);
            hardSkillRepository.save(skill);
            user.addDefaultHardSkill(skill);
        });

        dto.getTechProficiencies().forEach(tDto -> {
            TechProficiency tech = TechProficiencyMapper.toEntity(tDto, user);
            techProficiencyRepository.save(tech);
            user.addDefaultTechProficiency(tech);
        });

        dto.getCertifications().forEach(cDto -> {
            Certification cert = CertificationMapper.toEntity(cDto, user);
            certificationRepository.save(cert);
            user.addDefaultCertification(cert);
        });

        dto.getProjects().forEach(pDto -> {
            Project project = ProjectMapper.toEntity(pDto, user);
            projectRepository.save(project);
            user.addDefaultProject(project);
        });

        // ===== Save the user itself =====
        appUserRepository.save(user);
    }
}
