package com.learning;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class MiniOrderManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(MiniOrderManagementApplication.class, args);
    }
}
