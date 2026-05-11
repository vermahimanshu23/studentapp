package com.example.studentapp.config;

import com.example.studentapp.service.UserDetailsServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

        @Autowired
        private UserDetailsServiceImpl userDetailsService;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http)
                        throws Exception {

                http

                                // DISABLE CSRF
                                .csrf(csrf -> csrf.disable())

                                // USER SERVICE
                                .userDetailsService(userDetailsService)

                                // AUTHORIZATION
                                .authorizeHttpRequests(auth -> auth

                                                // =========================
                                                // PUBLIC PAGES
                                                // =========================

                                                .requestMatchers(
                                                                "/login")
                                                .permitAll()

                                                // =========================
                                                // ADMIN PAGES
                                                // =========================

                                                .requestMatchers(

                                                                "/students",
                                                                "/courses",

                                                                "/enroll",
                                                                "/save-enroll",
                                                                "/enrollments",

                                                                "/delete-course/**",
                                                                "/delete-enrollment/**",

                                                                "/attendance",
                                                                "/save-attendance",
                                                                "/attendance-list",

                                                                "/fees",
                                                                "/save-fees",
                                                                "/fees-list"

                                                ).hasRole("ADMIN")

                                                .requestMatchers(

                                                                "/my-courses",
                                                                "/available-courses",
                                                                "/student-enroll",

                                                                "/my-attendance",
                                                                "/my-fees",
                                                                "/pay-fees",
                                                                "/save-payment",
                                                                "/payment-history"

                                                ).hasRole("STUDENT")

                                                // =========================
                                                // BOTH ROLES
                                                // =========================

                                                .requestMatchers("/dashboard")
                                                .hasAnyRole("ADMIN", "STUDENT")

                                                // =========================
                                                // OTHER REQUESTS
                                                // =========================

                                                .anyRequest().authenticated())

                                // LOGIN
                                .formLogin(form -> form

                                                .loginPage("/login")

                                                .defaultSuccessUrl("/dashboard", true)

                                                .permitAll())

                                // LOGOUT
                                .logout(logout -> logout

                                                .logoutSuccessUrl("/login")

                                                .permitAll());

                return http.build();
        }

        // USER DETAILS SERVICE

        @Bean
        public UserDetailsService userDetailsService() {
                return userDetailsService;
        }

        // PASSWORD ENCODER

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }
}