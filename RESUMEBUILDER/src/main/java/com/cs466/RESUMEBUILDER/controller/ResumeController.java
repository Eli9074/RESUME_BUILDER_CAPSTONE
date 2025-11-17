package com.cs466.RESUMEBUILDER.controller;

import com.cs466.RESUMEBUILDER.data_transfer_objects.*;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.ApplicationType;
import com.cs466.RESUMEBUILDER.db_tables.Resume;
import com.cs466.RESUMEBUILDER.repositories.AppUserRepository;
import com.cs466.RESUMEBUILDER.service.ResumeService;
import com.cs466.RESUMEBUILDER.service.UserInfoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/resume")
public class ResumeController {

  private final ResumeService resumeService;
  private final UserInfoService userInfoService;
  private final AppUserRepository appUserRepository;

  public ResumeController(ResumeService resumeService,
                          UserInfoService userInfoService,
                          AppUserRepository appUserRepository) {
    this.resumeService = resumeService;
    this.userInfoService = userInfoService;
    this.appUserRepository = appUserRepository;
  }

  @GetMapping("/new")
  public String newResume(Model model, Principal principal) {
    ResumeDto resumeDto = new ResumeDto();
    JobDto job = new JobDto();
    job.getResponsibilities().add(new JobResponsibilityDto());
    // Add one blank item to each list for testing
    resumeDto.getNewEducations().add(new EducationDto());
    resumeDto.getNewJobs().add(job);
    resumeDto.getNewAwards().add(new AwardDto());
    resumeDto.getNewSoftSkills().add(new SoftSkillDto());
    resumeDto.getNewHardSkills().add(new HardSkillDto());
    resumeDto.getNewTechProficiencies().add(new TechProficiencyDto());
    resumeDto.getNewCertifications().add(new CertificationDto());
    resumeDto.getNewProjects().add(new ProjectDto());

    // ✅ Load defaults from logged-in user if available
    if (principal != null) {
      appUserRepository.findUserByUsername(principal.getName())
              .ifPresent(user -> {
                ResumeDto defaults = resumeService.createResumeFromUserDefaults(user);
                mergeResumeDtos(resumeDto, defaults);
              });
    }

    model.addAttribute("resumeDto", resumeDto);
    model.addAttribute("types", ApplicationType.values());
    return "new_resume";
  }

  @PostMapping("/save")
  public String saveResume(@Valid @ModelAttribute("resumeDto") ResumeDto resumeDto,
                           BindingResult errors,
                           Principal principal,
                           Model model) {

    if (errors.hasErrors()) {
      model.addAttribute("types", ApplicationType.values());
      return "new_resume";
    }

    resumeService.save(principal.getName(), resumeDto);
    return "redirect:/resume/list";
  }

  @GetMapping("/list")
  public String listResumes(Model model, Principal principal) {
    List<Resume> list = resumeService.findResumeByUsername(principal.getName());
    model.addAttribute("resumes", list);
    return "resume_list";
  }

  private void mergeResumeDtos(ResumeDto target, ResumeDto defaults) {
    target.setNewEducations(defaults.getNewEducations());
    target.setNewJobs(defaults.getNewJobs());
    target.setNewAwards(defaults.getNewAwards());
    target.setNewSoftSkills(defaults.getNewSoftSkills());
    target.setNewHardSkills(defaults.getNewHardSkills());
    target.setNewTechProficiencies(defaults.getNewTechProficiencies());
    target.setNewCertifications(defaults.getNewCertifications());
    target.setNewProjects(defaults.getNewProjects());
  }

}
