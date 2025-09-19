package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.repositories.AppUserRepository;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
/**
 *This class is used mostly to grab user data from the database and send it to the security to validate it
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final AppUserRepository userRepository;

    public CustomUserDetailsService(AppUserRepository userRepository) {
        this.userRepository = userRepository;
    }
    //This is the only required method for this class and its job is to grab the user info from the database
    //using the username
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser u = userRepository.findUserByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        String[] roles = u.getRoles().stream()
                .map(r -> r.getName().replace("ROLE_", ""))
                .toArray(String[]::new);
    //populating springs built in "User" class
        return User.builder()
                .username(u.getUsername())
                .password(u.getPassword())
                .roles(roles)
                .build();
    }
}