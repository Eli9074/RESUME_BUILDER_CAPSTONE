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
    public String newUserInfo(Model model) {
        UserInfoDto dto = new UserInfoDto();

        JobDto job = new JobDto();
        job.getResponsibilities().add(new JobResponsibilityDto());

        dto.getEducations().add(new EducationDto());
        dto.getJobs().add(job);
        dto.getAwards().add(new AwardDto());
        dto.getSoftSkills().add(new SoftSkillDto());
        dto.getHardSkills().add(new HardSkillDto());
        dto.getTechProficiencies().add(new TechProficiencyDto());
        dto.getCertifications().add(new CertificationDto());
        dto.getProjects().add(new ProjectDto());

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
