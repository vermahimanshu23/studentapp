package com.example.studentapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String dashboard(Authentication auth) {
        System.out.println(auth.getAuthorities());

        String role = auth.getAuthorities().toString();

        if (role.contains("ADMIN")) {
            return "admin-dashboard";
        } else {
            return "student-dashboard";
        }
    }
}