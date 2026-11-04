package com.example.groupCalendar.controllers;

import com.example.groupCalendar.entity.Event;
import com.example.groupCalendar.entity.Group;
import com.example.groupCalendar.entity.User;
import com.example.groupCalendar.repositories.EventRepository;
import com.example.groupCalendar.repositories.GroupRepository;
import com.example.groupCalendar.repositories.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventRepository eventRepository;
    private final GroupRepository groupRepository;
    private final UserRepository userRepository;

    public EventController(EventRepository eventRepository, GroupRepository groupRepository, UserRepository userRepository) {
        this.eventRepository = eventRepository;
        this.groupRepository = groupRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Event> getEventsByGroup(@RequestParam Long groupId) {
        return eventRepository.findByGroupId(groupId);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Event>> getAllUserEvents(@AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        List<Long> groupIds = user.getGroups().stream()
                .map(Group::getId)
                .collect(Collectors.toList());

        if (groupIds.isEmpty()) {
            return ResponseEntity.ok(List.of());
        }

        List<Event> events = eventRepository.findByGroupIdIn(groupIds);
        return ResponseEntity.ok(events);
    }

    @PostMapping
    public ResponseEntity<Event> createEvent(@RequestParam Long groupId, @RequestBody Event event) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono grupy"));

        event.setGroup(group);
        Event savedEvent = eventRepository.save(event);
        return ResponseEntity.ok(savedEvent);
    }
}