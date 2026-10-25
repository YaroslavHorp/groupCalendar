package com.example.groupCalendar.configs;

import com.example.groupCalendar.entity.User;
import com.example.groupCalendar.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("testuser").isEmpty()) {
                User user = new User();
                user.setUsername("testuser");

                user.setPassword(passwordEncoder.encode("haslo"));
                user.setRole("ROLE_USER");

                userRepository.save(user);
                System.out.println(">>> Utworzono użytkownika testowego: testuser / haslo");
            }
        };
    }
}