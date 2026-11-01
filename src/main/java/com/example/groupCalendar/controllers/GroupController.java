package com.example.groupCalendar.controllers;

import com.example.groupCalendar.entity.Group;
import com.example.groupCalendar.entity.User;
import com.example.groupCalendar.repositories.GroupRepository;
import com.example.groupCalendar.repositories.UserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/groups")
public class GroupController {

    private final GroupRepository groupRepository;
    private final UserRepository userRepository;

    public GroupController(GroupRepository groupRepository, UserRepository userRepository) {
        this.groupRepository = groupRepository;
        this.userRepository = userRepository;
    }

    @PostMapping("/create")
    public String createGroup(@ModelAttribute Group group, @AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();

        // Zapisz grupę i powiąż z aktualnym użytkownikiem
        Group savedGroup = groupRepository.save(group);
        savedGroup.getUsers().add(user);
        user.getGroups().add(savedGroup);

        groupRepository.save(savedGroup);
        userRepository.save(user);

        return "redirect:/?groupId=" + savedGroup.getId();
    }
}