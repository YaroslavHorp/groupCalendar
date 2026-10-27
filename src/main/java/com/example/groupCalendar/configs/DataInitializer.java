package com.example.groupCalendar.configs;

import com.example.groupCalendar.entity.Event;
import com.example.groupCalendar.entity.User;
import com.example.groupCalendar.repositories.EventRepository;
import com.example.groupCalendar.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserRepository userRepository,
                                      EventRepository eventRepository,
                                      PasswordEncoder passwordEncoder) {
        return args -> {
            User user = userRepository.findByUsername("testuser").orElseGet(() -> {
                User newUser = new User();
                newUser.setUsername("testuser");
                newUser.setPassword(passwordEncoder.encode("zaq1@WSX"));
                newUser.setRole("ROLE_USER");
                return userRepository.save(newUser);
            });

            if (eventRepository.findByUser(user).isEmpty()) {
                Event ev1 = new Event();
                ev1.setTitle("Spotkanie zespołowe");
                ev1.setStart(LocalDateTime.now().plusDays(1).withHour(10).withMinute(0));
                ev1.setEnd(LocalDateTime.now().plusDays(1).withHour(11).withMinute(30));
                ev1.setAllDay(false);
                ev1.setUser(user);
                eventRepository.save(ev1);

                Event ev2 = new Event();
                ev2.setTitle("Projekt ze Spring Boota");
                ev2.setStart(LocalDateTime.now().plusDays(3));
                ev2.setEnd(LocalDateTime.now().plusDays(3));
                ev2.setAllDay(true);
                ev2.setUser(user);
                eventRepository.save(ev2);

                System.out.println(">>> Dodano przykładowe wydarzenia dla użytkownika testuser!");
            }
        };
    }
}