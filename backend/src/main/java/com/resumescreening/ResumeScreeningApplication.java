package com.resumescreening;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application
 */
@SpringBootApplication
public class ResumeScreeningApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(ResumeScreeningApplication.class, args);
        System.out.println("===========================================");
        System.out.println("AI Resume Screening System Started!");
        System.out.println("Backend API: http://localhost:8080");
        System.out.println("===========================================");
    }
}
