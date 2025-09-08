package com.example.calendar.service;

import com.example.calendar.entity.Event;
import com.example.calendar.repository.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EventService 
{
    private EventRepository repository;

    public EventService(EventRepository repository) 
    {
        this.repository = repository;
    }

    public List<Event> getAllEvents() 
    {
        return repository.findAll();
    }

    public void addEvent(Event event) 
    {
        repository.save(event);
    }

    public void deleteEvent(Long id) 
    {
        repository.deleteById(id);
    }
}
