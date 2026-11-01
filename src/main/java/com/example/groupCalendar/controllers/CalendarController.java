package com.example.groupCalendar.controllers;

import com.example.groupCalendar.entity.User;
import com.example.groupCalendar.repositories.UserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalendarController {

    private final UserRepository userRepository;

    public CalendarController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping({"/", "/calendar"})
    public String calendarPage(Model model,
                               @AuthenticationPrincipal UserDetails userDetails,
                               @RequestParam(required = false) Long groupId) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();

        model.addAttribute("user", user);
        model.addAttribute("groups", user.getGroups());

        var selectedGroup = user.getGroups().stream()
                .filter(g -> groupId == null || g.getId().equals(groupId))
                .findFirst()
                .orElse(null);

        model.addAttribute("selectedGroup", selectedGroup);
        return "calendar";
    }
}