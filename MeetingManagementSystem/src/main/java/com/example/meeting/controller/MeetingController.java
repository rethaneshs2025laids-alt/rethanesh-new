package com.example.meeting.controller;
import com.example.meeting.model.Meeting;
import com.example.meeting.service.MeetingService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
@Controller
public class MeetingController {
    private final MeetingService service;
    public MeetingController(MeetingService service) { this.service = service; }
    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("meetings", service.getAll());
        model.addAttribute("upcoming", service.getUpcoming());
        model.addAttribute("totalMeetings", service.countAll());
        model.addAttribute("upcomingCount", service.countUpcoming());
        return "dashboard";
    }
    @GetMapping("/meetings") public String meetings(Model model) { model.addAttribute("meetings", service.getAll()); return "meetings"; }
    @GetMapping("/meetings/new") public String createForm(Model model) { model.addAttribute("meeting", new Meeting()); return "meeting-form"; }
    @GetMapping("/meetings/edit/{id}") public String editForm(@PathVariable Long id, Model model) { model.addAttribute("meeting", service.getById(id)); return "meeting-form"; }
    @PostMapping("/meetings/save") public String save(@Valid @ModelAttribute Meeting meeting, BindingResult result) {
        if (result.hasErrors()) return "meeting-form";
        service.save(meeting); return "redirect:/meetings";
    }
    @PostMapping("/meetings/delete/{id}") public String delete(@PathVariable Long id) { service.delete(id); return "redirect:/meetings"; }
}
