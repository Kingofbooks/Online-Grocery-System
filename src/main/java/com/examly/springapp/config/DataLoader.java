package com.examly.springapp.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.examly.springapp.model.User;
import com.examly.springapp.model.UserRole;
import com.examly.springapp.repository.UserRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Only add admin if it doesn't exist
            if (!userRepository.existsByEmail("admin@system.com")) {
                User admin = new User();
                admin.setEmail("admin@system.com");
                admin.setPassword(passwordEncoder.encode("Admin@123"));
                admin.setName("System Admin");
                admin.setRole(UserRole.ADMIN);
                userRepository.save(admin);
            }
        };
    }
}
