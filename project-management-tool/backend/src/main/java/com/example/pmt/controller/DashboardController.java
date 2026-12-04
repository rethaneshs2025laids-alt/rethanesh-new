package com.example.pmt.controller;

import com.example.pmt.model.*;
import com.example.pmt.repository.*;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final ProjectRepository projects;
    private final TaskRepository tasks;
    public DashboardController(ProjectRepository projects,TaskRepository tasks){this.projects=projects;this.tasks=tasks;}

    @GetMapping public Map<String,Object> summary(){
        List<Project> ps=projects.findAll(); List<Task> ts=tasks.findAll();
        long completed=ts.stream().filter(t->t.getStatus()==TaskStatus.DONE).count();
        long overdue=ts.stream().filter(t->t.getDueDate()!=null && t.getDueDate().isBefore(LocalDate.now()) && t.getStatus()!=TaskStatus.DONE).count();
        Map<String,Object> out=new LinkedHashMap<>();
        out.put("totalProjects",ps.size());out.put("activeProjects",ps.stream().filter(p->p.getStatus()==ProjectStatus.ACTIVE).count());
        out.put("totalTasks",ts.size());out.put("completedTasks",completed);out.put("overdueTasks",overdue);
        out.put("todoTasks",ts.stream().filter(t->t.getStatus()==TaskStatus.TODO).count());
        out.put("inProgressTasks",ts.stream().filter(t->t.getStatus()==TaskStatus.IN_PROGRESS).count());
        out.put("completionRate",ts.isEmpty()?0:(int)Math.round(completed*100.0/ts.size()));
        return out;
    }
}
