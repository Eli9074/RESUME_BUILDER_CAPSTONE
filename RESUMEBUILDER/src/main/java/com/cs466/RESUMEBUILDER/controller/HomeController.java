package com.cs466.RESUMEBUILDER.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home(Principal p, Model m) {
        m.addAttribute("username", p.getName());
        return "home";
    }

    @GetMapping("/sample_resume")
    public String sampleResume() {
        return "sample_resume";
    }
}
