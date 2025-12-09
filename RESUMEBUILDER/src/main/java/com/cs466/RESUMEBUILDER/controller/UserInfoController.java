package com.cs466.RESUMEBUILDER.controller;

import com.cs466.RESUMEBUILDER.data_transfer_objects.*;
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

@Controller
@RequestMapping("/user-info")
public class UserInfoController {

    private final UserInfoService userInfoService;

    public UserInfoController(UserInfoService userInfoService) {
        this.userInfoService = userInfoService;
    }

    @GetMapping("/new")
    public String newUserInfo(Model model, Principal principal) {
        UserInfoDto dto;

        try {
            // Try to load existing user data
            dto = userInfoService.loadExistingUserData(principal.getName());
        } catch (RuntimeException e) {
            // User not found or no existing data: fall back to blank DTO
            dto = new UserInfoDto();
        }

        if (dto.getFirstName() == null) dto.setFirstName("");
        if (dto.getLastName() == null) dto.setLastName("");
        if (dto.getPronouns() == null) dto.setPronouns("");
        if (dto.getLinkedin() == null) dto.setLinkedin("");
        if (dto.getGithub() == null) dto.setGithub("");
        if (dto.getPhoneNumber() == null) dto.setPhoneNumber("");

        // Ensure at least one blank entry in each list for Thymeleaf
        if (dto.getEducations().isEmpty()) dto.getEducations().add(new EducationDto());
        if (dto.getJobs().isEmpty()) {
            JobDto job = new JobDto();
            job.getResponsibilities().add(new JobResponsibilityDto());
            dto.getJobs().add(job);
        }
        if (dto.getAwards().isEmpty()) dto.getAwards().add(new AwardDto());
        if (dto.getSoftSkills().isEmpty()) dto.getSoftSkills().add(new SoftSkillDto());
        if (dto.getHardSkills().isEmpty()) dto.getHardSkills().add(new HardSkillDto());
        if (dto.getTechProficiencies().isEmpty()) dto.getTechProficiencies().add(new TechProficiencyDto());
        if (dto.getCertifications().isEmpty()) dto.getCertifications().add(new CertificationDto());
        if (dto.getProjects().isEmpty()) dto.getProjects().add(new ProjectDto());

        model.addAttribute("userInfoDto", dto);
        return "user_info";
    }

    @PostMapping("/save")
    public String saveUserInfo(@Valid @ModelAttribute("userInfoDto") UserInfoDto userInfoDto,
                               BindingResult errors,
                               Principal principal,
                               Model model) {

        if (errors.hasErrors()) {
            return "user_info";
        }

        userInfoService.save(principal.getName(), userInfoDto);
        return "redirect:/";
    }
}
