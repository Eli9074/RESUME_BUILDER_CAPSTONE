package com.cs466.RESUMEBUILDER;

import com.cs466.RESUMEBUILDER.repositories.AppUserRepository;
import com.cs466.RESUMEBUILDER.repositories.RoleRepository;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import com.cs466.RESUMEBUILDER.db_tables.Role;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class ResumeBuilderApplication {

	public static void main(String[] args) {
		SpringApplication.run(ResumeBuilderApplication.class, args);
	}

//Adding an admin user on startup
	@Bean
	public CommandLineRunner seedData(AppUserRepository appUserRepository,
									  RoleRepository roleRepository,
									  PasswordEncoder pw) {
		return args -> {
			// 1) Ensure roles exist
			Role userRole = roleRepository.findRoleByName("ROLE_USER")
					.orElseGet(() -> roleRepository.save(new Role("ROLE_USER")));
			Role adminRole = roleRepository.findRoleByName("ROLE_ADMIN")
					.orElseGet(() -> roleRepository.save(new Role("ROLE_ADMIN")));

			// 2) Ensure an admin user exists
			if (!appUserRepository.existsByUsername("admin")) {
				AppUser admin = new AppUser();
				admin.setUsername("admin");
				admin.setPassword(pw.encode("adminpass"));
				admin.setEnabled(true);
				admin.getRoles().add(userRole);
				admin.getRoles().add(adminRole);
				appUserRepository.save(admin);
				System.out.println(">>> Seeded default admin/adminpass");
			}
		};
	}

}
