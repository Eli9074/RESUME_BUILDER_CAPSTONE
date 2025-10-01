package com.cs466.RESUMEBUILDER.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/resume")
public class ResumeController {

    @GetMapping("/new")
    public String newResume() {
    
        return "new_resume";
    }

    @GetMapping("/list")
    public String listResumes() {

        return "resume_list";
    }
}
