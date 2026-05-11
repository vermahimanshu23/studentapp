package com.example.studentapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// import org.springframework.context.annotation.Bean;
// import org.springframework.boot.CommandLineRunner;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class StudentappApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentappApplication.class, args);
    }

    // // 🔥 Temporary code to generate encrypted password
    // @Bean
    // public CommandLineRunner run() {
    //     return args -> {
    //         BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    //         System.out.println("Encrypted Password: " + encoder.encode("123"));
    //     };
    // }
}