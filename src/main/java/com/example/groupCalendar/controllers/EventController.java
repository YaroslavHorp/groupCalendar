package com.example.groupCalendar.controllers;

import com.example.groupCalendar.entity.Event;
import com.example.groupCalendar.entity.Group;
import com.example.groupCalendar.repositories.EventRepository;
import com.example.groupCalendar.repositories.GroupRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventRepository eventRepository;
    private final GroupRepository groupRepository;

    public EventController(EventRepository eventRepository, GroupRepository groupRepository) {
        this.eventRepository = eventRepository;
        this.groupRepository = groupRepository;
    }

    @GetMapping
    public List<Event> getEventsByGroup(@RequestParam Long groupId) {
        return eventRepository.findByGroupId(groupId);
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