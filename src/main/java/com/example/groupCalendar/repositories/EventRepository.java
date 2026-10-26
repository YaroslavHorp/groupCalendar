package com.example.groupCalendar.repositories;


import com.example.groupCalendar.entity.Event;
import com.example.groupCalendar.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByUser(User user);
}
