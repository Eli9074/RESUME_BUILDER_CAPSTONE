package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.repositories.AppUserRepository;
import com.cs466.RESUMEBUILDER.repositories.RoleRepository;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.data_transfer_objects.RegistrationRequest;
import com.cs466.RESUMEBUILDER.db_tables.Role;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

/**
 * This Service takes in the registrationRequest from the registration screen, checks if all
 * the info is correct/available, and then creates and saves a user in the database
 */
@Service
public class RegistrationService {
    private final AppUserRepository appUserRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder encoder;

    public RegistrationService(AppUserRepository appUserRepository, PasswordEncoder encoder, RoleRepository roleRepository) {
        this.appUserRepository = appUserRepository;
        this.roleRepository = roleRepository;
        this.encoder = encoder;
    }

    public void register(RegistrationRequest req, BindingResult errors) {
        // Check username/email uniqueness
        if (appUserRepository.existsByUsername(req.getUsername())) {
            errors.rejectValue("username", "duplicate", "Username already taken");
        }
        roleRepository.findRoleByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_USER"))); // ensure role exists

        // Check password match
        if (!req.getPassword().equals(req.getConfirmPassword())) {
            errors.rejectValue("confirmPassword", "mismatch", "Passwords do not match");
        }

        if (errors.hasErrors()) {
            return; // abort on validation errors
        }

        // Build and save user
        AppUser user = new AppUser();
        user.setUsername(req.getUsername());
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setEnabled(true);

        Role userRole = roleRepository.findRoleByName("ROLE_USER").get();
        user.getRoles().add(userRole);

        appUserRepository.save(user);
    }
}

