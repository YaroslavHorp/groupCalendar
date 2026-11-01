package com.example.groupCalendar.configs;

import com.example.groupCalendar.entity.Event;
import com.example.groupCalendar.entity.Group;
import com.example.groupCalendar.entity.User;
import com.example.groupCalendar.repositories.EventRepository;
import com.example.groupCalendar.repositories.GroupRepository;
import com.example.groupCalendar.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserRepository userRepository,
                                      EventRepository eventRepository,
                                      GroupRepository groupRepository,
                                      PasswordEncoder passwordEncoder) {
        return args -> {
            User user = userRepository.findByUsername("testuser").orElseGet(() -> {
                User newUser = new User();
                newUser.setUsername("testuser");
                newUser.setPassword(passwordEncoder.encode("zaq1@WSX"));
                newUser.setRole("ROLE_USER");
                return userRepository.save(newUser);
            });

            Group defaultGroup = groupRepository.findByName("Zespół Projektowy").orElseGet(() -> {
                Group newGroup = new Group();
                newGroup.setName("Zespół Projektowy");
                return groupRepository.save(newGroup);
            });

            if (!user.getGroups().contains(defaultGroup)) {
                user.getGroups().add(defaultGroup);
                defaultGroup.getUsers().add(user);
                userRepository.save(user);
            }

            if (eventRepository.findAll().isEmpty()) {
                Event ev1 = new Event();
                ev1.setTitle("Spotkanie zespołowe");
                ev1.setStart(LocalDate.now().plusDays(1)); // Używamy LocalDate
                ev1.setEnd(LocalDate.now().plusDays(1));
                ev1.setAllDay(false);
                ev1.setGroup(defaultGroup);
                eventRepository.save(ev1);

                Event ev2 = new Event();
                ev2.setTitle("Projekt ze Spring Boota");
                ev2.setStart(LocalDate.now().plusDays(3));
                ev2.setEnd(LocalDate.now().plusDays(3));
                ev2.setAllDay(true);
                ev2.setGroup(defaultGroup);
                eventRepository.save(ev2);

                System.out.println(">>> Dodano przykładowe wydarzenia!");
            }
        };
    }
}