package com.chetraseng.taskflow_api.config;

import com.chetraseng.taskflow_api.models.User;
import com.chetraseng.taskflow_api.models.Role;
import com.chetraseng.taskflow_api.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedUsers(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {

            // Prevent duplicate admin creation
            if (userRepository.findByEmail("admin@example.com").isPresent()) {
                return;
            }

            User admin = new User();
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("password123"));
            admin.setFirstName("Admin");
            admin.setLastName("User");
            admin.setRole(Role.ADMIN);
            admin.setEnabled(true);

            userRepository.save(admin);

            System.out.println(
                    "✅ Seeded admin user → email: admin@example.com | password: password123");
        };
    }
}
