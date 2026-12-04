package com.example.pmt.service;

import com.example.pmt.dto.ProjectRequest;
import com.example.pmt.model.Project;
import com.example.pmt.model.Task;
import com.example.pmt.repository.ProjectRepository;
import com.example.pmt.repository.TaskRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository projects;
    private final TaskRepository tasks;
    public ProjectService(ProjectRepository projects, TaskRepository tasks){this.projects=projects;this.tasks=tasks;}

    public List<Project> all(){return projects.findAll();}
    public Project get(Long id){return projects.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Project not found"));}
    public Project save(ProjectRequest r, Long id){
        Project p = id == null ? new Project() : get(id);
        p.setName(r.getName().trim()); p.setDescription(r.getDescription()); p.setOwner(r.getOwner().trim());
        p.setStatus(r.getStatus()); p.setStartDate(r.getStartDate()); p.setEndDate(r.getEndDate());
        return projects.save(p);
    }
    public void delete(Long id){
        Project p=get(id);
        List<Task> projectTasks=tasks.findByProjectIdOrderByIdDesc(id);
        tasks.deleteAll(projectTasks);
        projects.delete(p);
    }
}
