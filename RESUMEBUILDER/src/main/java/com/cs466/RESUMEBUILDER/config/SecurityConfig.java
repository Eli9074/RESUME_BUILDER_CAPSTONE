package com.cs466.RESUMEBUILDER.config;


import com.cs466.RESUMEBUILDER.service.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

/**
 * This page directs users to the login screen, grants their permissions, encrypts passwords, and directs to the userDetailsService
 * in order to store user info in database
 */
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final CustomUserDetailsService userDetailsService;
    private final RoleBasedSuccessHandler successHandler;

    public SecurityConfig(CustomUserDetailsService userDetailsService,
                          RoleBasedSuccessHandler successHandler) {
        this.userDetailsService = userDetailsService;
        this.successHandler = successHandler;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http,
                                           DaoAuthenticationProvider authProvider) throws Exception {
        http
                //allows anyone to see css, login and register screen with no permissions
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/css/**", "/register", "/login", "/error").permitAll()
                        //allow access to the database console
                        .requestMatchers("/database/**").permitAll()
                        //admin requires role admin
                        .requestMatchers("/admin").hasRole("ADMIN")
                        //all other routes require authentication
                        .anyRequest().authenticated()
                )
                //Extra code to allow database console (POSTs to .do and iframe)
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers(new AntPathRequestMatcher("/database/**"))
                ).headers(headers -> headers
                        .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin)
                )
                //tells it that custom login page is at /login and redirects after that based on role
                .formLogin(form -> form
                        .loginPage("/login")
                        .successHandler(successHandler)   // ← role‐based redirect
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutRequestMatcher(new AntPathRequestMatcher("/logout", "GET"))
                        .logoutSuccessUrl("/login?logout")
                )
                //tells spring to use the custom authentication logic below
                .authenticationProvider(authProvider);
        return http.build();
    }

    @Bean
    public DaoAuthenticationProvider authenticationProvider(PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        //this sets up our database connection for security using userdetailsservice
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }
    //This tells spring to encrypt passwords using bcrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}