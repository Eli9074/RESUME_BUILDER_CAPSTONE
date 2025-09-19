package com.cs466.RESUMEBUILDER.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {
    @GetMapping("/admin")
    public String admin(Model model) {
        // you can add any db_tables attributes here
        return "admin";  // resolves to src/main/resources/templates/admin.html
    }
}
