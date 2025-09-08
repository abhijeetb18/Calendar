package com.example.calendar.controller;

import com.example.calendar.entity.Event;
import com.example.calendar.service.EventService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EventController 
{

    private EventService service;

    public EventController(EventService service) 
    {
        this.service = service;
    }

    @GetMapping("/")
    public String viewHome(Model model) 
    {
        model.addAttribute("events", service.getAllEvents());
        return "index";
    }

    @GetMapping("/add")
    public String addEventPage(Model model) 
    {
        model.addAttribute("event", new Event());
        return "add-event";
    }

    @PostMapping("/add")
    public String addEvent(Event event) 
    {
        service.addEvent(event);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteEvent(@PathVariable Long id) {
        service.deleteEvent(id);
        return "redirect:/";
    }
}

