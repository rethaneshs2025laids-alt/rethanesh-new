package com.example.pmt.service;

import com.example.pmt.dto.TaskRequest;
import com.example.pmt.model.*;
import com.example.pmt.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Locale;

@Service
public class TaskService {
    private final TaskRepository tasks;
    private final ProjectRepository projects;
    public TaskService(TaskRepository tasks, ProjectRepository projects){this.tasks=tasks;this.projects=projects;}

    public List<Task> all(Long projectId, String status, String priority, String search){
        return (projectId == null ? tasks.findAllByOrderByIdDesc() : tasks.findByProjectIdOrderByIdDesc(projectId))
            .stream()
            .filter(t -> status == null || status.isBlank() || t.getStatus().name().equalsIgnoreCase(status))
            .filter(t -> priority == null || priority.isBlank() || t.getPriority().name().equalsIgnoreCase(priority))
            .filter(t -> search == null || search.isBlank() || t.getTitle().toLowerCase(Locale.ROOT).contains(search.toLowerCase(Locale.ROOT))
                    || (t.getAssignee()!=null && t.getAssignee().toLowerCase(Locale.ROOT).contains(search.toLowerCase(Locale.ROOT))))
            .toList();
    }
    public Task get(Long id){return tasks.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Task not found"));}
    public Task save(TaskRequest r, Long id){
        Task t=id==null?new Task():get(id);
        Project p=projects.findById(r.getProjectId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Project not found"));
        t.setTitle(r.getTitle().trim());t.setDescription(r.getDescription());t.setAssignee(r.getAssignee().trim());
        t.setPriority(r.getPriority());t.setStatus(r.getStatus());t.setDueDate(r.getDueDate());t.setProject(p);
        return tasks.save(t);
    }
    public Task changeStatus(Long id, TaskStatus status){Task t=get(id);t.setStatus(status);return tasks.save(t);}
    public void delete(Long id){tasks.delete(get(id));}
}
