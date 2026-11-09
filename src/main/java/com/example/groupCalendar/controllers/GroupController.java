package com.example.groupCalendar.controllers;

import com.example.groupCalendar.entity.Group;
import com.example.groupCalendar.entity.User;
import com.example.groupCalendar.repositories.GroupRepository;
import com.example.groupCalendar.repositories.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    private final GroupRepository groupRepository;
    private final UserRepository userRepository;

    public GroupController(GroupRepository groupRepository, UserRepository userRepository) {
        this.groupRepository = groupRepository;
        this.userRepository = userRepository;
    }

    @PostMapping("/{groupId}/members")
    public ResponseEntity<?> addUserToGroup(@PathVariable Long groupId, @RequestBody Map<String, String> payload) {
        String username = payload.get("username");
        if (username == null || username.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Nazwa użytkownika nie może być pusta.");
        }

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono grupy."));

        User user = userRepository.findByUsername(username.trim())
                .orElse(null);

        if (user == null) {
            return ResponseEntity.badRequest().body("Nie znaleziono użytkownika o podanej nazwie.");
        }

        if (group.getUsers().contains(user)) {
            return ResponseEntity.badRequest().body("Użytkownik już należy do tej grupy.");
        }

        group.getUsers().add(user);
        user.getGroups().add(group);

        groupRepository.save(group);
        userRepository.save(user);

        return ResponseEntity.ok().body(Map.of("message", "Dodano użytkownika do grupy!"));
    }
}