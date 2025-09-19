package com.cs466.RESUMEBUILDER.controller;


import com.cs466.RESUMEBUILDER.data_transfer_objects.RegistrationRequest;
import com.cs466.RESUMEBUILDER.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistrationController {
    private final RegistrationService regService;

    public RegistrationController(RegistrationService regService) {
        this.regService = regService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("registrationRequest", new RegistrationRequest());
        return "register";
    }

    @PostMapping("/register")
    public String processRegistration(
            @ModelAttribute("registrationRequest")
            @Valid RegistrationRequest request,
            BindingResult errors,
            Model model
    ) {
        regService.register(request, errors);

        if (errors.hasErrors()) {
            return "register";
        }
        //Brings you back to login page
        return "redirect:/login?registered";
    }
}
