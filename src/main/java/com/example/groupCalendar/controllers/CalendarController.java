package com.example.groupCalendar.controllers;

import com.example.groupCalendar.entity.Group;
import com.example.groupCalendar.entity.User;
import com.example.groupCalendar.repositories.GroupRepository;
import com.example.groupCalendar.repositories.UserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalendarController {

    private final UserRepository userRepository;
    private final GroupRepository groupRepository;

    public CalendarController(UserRepository userRepository, GroupRepository groupRepository) {
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
    }

    @GetMapping({"/", "/calendar"})
    public String calendarPage(Model model,
                               @AuthenticationPrincipal UserDetails userDetails,
                               @RequestParam(required = false) Long groupId,
                               @RequestParam(required = false, defaultValue = "false") boolean all) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();

        model.addAttribute("user", user);
        model.addAttribute("groups", user.getGroups());
        model.addAttribute("isAllEvents", all);

        Group selectedGroup = null;
        if (!all) {
            if (groupId != null) {
                selectedGroup = user.getGroups().stream()
                        .filter(g -> g.getId().equals(groupId))
                        .findFirst()
                        .orElse(null);
            } else if (!user.getGroups().isEmpty()) {
                selectedGroup = user.getGroups().iterator().next();
            }
        }

        model.addAttribute("selectedGroup", selectedGroup);
        return "calendar";
    }

    @PostMapping("/groups")
    public String createGroup(@RequestParam String name, @AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();

        Group newGroup = new Group();
        newGroup.setName(name);

        newGroup.getUsers().add(user);
        user.getGroups().add(newGroup);

        groupRepository.save(newGroup);

        return "redirect:/";
    }
}