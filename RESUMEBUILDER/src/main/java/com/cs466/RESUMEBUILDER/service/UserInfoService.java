package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.data_transfer_objects.*;
import com.cs466.RESUMEBUILDER.db_tables.*;
import com.cs466.RESUMEBUILDER.entity_mappers.*;
import com.cs466.RESUMEBUILDER.repositories.*;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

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

            user.setFirstName(dto.getFirstName());
            user.setLastName(dto.getLastName());
            user.setPronouns(dto.getPronouns());
            user.setLinkedInLink(dto.getLinkedin());
            user.setGithubLink(dto.getGithub());
            user.setPhoneNumber(dto.getPhoneNumber());

            // Use replaceIfExisting methods for each entity type
            dto.getEducations().forEach(eDto -> user.addDefaultEducation(replaceEducationIfExisting(eDto, user)));
            dto.getJobs().forEach(jDto -> user.addDefaultJob(replaceJobIfExisting(jDto, user)));
            dto.getAwards().forEach(aDto -> user.addDefaultAward(replaceAwardIfExisting(aDto, user)));
            dto.getSoftSkills().forEach(sDto -> user.addDefaultSoftSkill(replaceSoftSkillIfExisting(sDto, user)));
            dto.getHardSkills().forEach(hDto -> user.addDefaultHardSkill(replaceHardSkillIfExisting(hDto, user)));
            dto.getTechProficiencies().forEach(tDto -> user.addDefaultTechProficiency(replaceTechProficiencyIfExisting(tDto, user)));
            dto.getCertifications().forEach(cDto -> user.addDefaultCertification(replaceCertificationIfExisting(cDto, user)));
            dto.getProjects().forEach(pDto -> user.addDefaultProject(replaceProjectIfExisting(pDto, user)));

            appUserRepository.save(user);
        }

        // ----- replaceIfExisting methods -----
        public Education replaceEducationIfExisting(EducationDto dto, AppUser user) {
            Education probe = EducationMapper.toEntity(dto, user);
            probe.setId(null);
            return educationRepository.findOne(Example.of(probe)).orElseGet(() -> educationRepository.save(probe));
        }

        public Job replaceJobIfExisting(JobDto dto, AppUser user) {
            Job probe = JobMapper.toEntity(dto, user);
            probe.setId(null);
            return jobRepository.findOne(Example.of(probe)).orElseGet(() -> jobRepository.save(probe));
        }

        public Award replaceAwardIfExisting(AwardDto dto, AppUser user) {
            Award probe = AwardMapper.toEntity(dto, user);
            probe.setId(null);
            return awardRepository.findOne(Example.of(probe)).orElseGet(() -> awardRepository.save(probe));
        }

        public SoftSkill replaceSoftSkillIfExisting(SoftSkillDto dto, AppUser user) {
            SoftSkill probe = SoftSkillMapper.toEntity(dto, user);
            probe.setId(null);
            return softSkillRepository.findOne(Example.of(probe)).orElseGet(() -> softSkillRepository.save(probe));
        }

        public HardSkill replaceHardSkillIfExisting(HardSkillDto dto, AppUser user) {
            HardSkill probe = HardSkillMapper.toEntity(dto, user);
            probe.setId(null);
            return hardSkillRepository.findOne(Example.of(probe)).orElseGet(() -> hardSkillRepository.save(probe));
        }

        public TechProficiency replaceTechProficiencyIfExisting(TechProficiencyDto dto, AppUser user) {
            TechProficiency probe = TechProficiencyMapper.toEntity(dto, user);
            probe.setId(null);
            return techProficiencyRepository.findOne(Example.of(probe)).orElseGet(() -> techProficiencyRepository.save(probe));
        }

        public Certification replaceCertificationIfExisting(CertificationDto dto, AppUser user) {
            Certification probe = CertificationMapper.toEntity(dto, user);
            probe.setId(null);
            return certificationRepository.findOne(Example.of(probe)).orElseGet(() -> certificationRepository.save(probe));
        }

        public Project replaceProjectIfExisting(ProjectDto dto, AppUser user) {
            Project probe = ProjectMapper.toEntity(dto, user);
            probe.setId(null);
            return projectRepository.findOne(Example.of(probe)).orElseGet(() -> projectRepository.save(probe));
        }

        @Transactional(readOnly = true)
        public UserInfoDto loadExistingUserData(String username) {
            AppUser user = appUserRepository.findUserByUsername(username)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            UserInfoDto dto = new UserInfoDto();

            dto.setFirstName(user.getFirstName());
            dto.setLastName(user.getLastName());
            dto.setPronouns(user.getPronouns());
            dto.setLinkedin(user.getLinkedInLink());
            dto.setGithub(user.getGithubLink());
            dto.setPhoneNumber(user.getPhoneNumber());

            // Grab all existing data for this user
            dto.setEducations(user.getDefaultEducations().stream().map(EducationMapper::toDto).collect(Collectors.toList()));
            dto.setJobs(user.getDefaultJobs().stream().map(JobMapper::toDto).collect(Collectors.toList()));
            dto.setAwards(user.getDefaultAwards().stream().map(AwardMapper::toDto).collect(Collectors.toList()));
            dto.setSoftSkills(user.getDefaultSoftSkills().stream().map(SoftSkillMapper::toDto).collect(Collectors.toList()));
            dto.setHardSkills(user.getDefaultHardSkills().stream().map(HardSkillMapper::toDto).collect(Collectors.toList()));
            dto.setTechProficiencies(user.getDefaultTechProficiencies().stream().map(TechProficiencyMapper::toDto).collect(Collectors.toList()));
            dto.setCertifications(user.getDefaultCertifications().stream().map(CertificationMapper::toDto).collect(Collectors.toList()));
            dto.setProjects(user.getDefaultProjects().stream().map(ProjectMapper::toDto).collect(Collectors.toList()));

            return dto;
        }
    }
