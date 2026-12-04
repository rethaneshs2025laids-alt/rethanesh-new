package com.example.pmt.controller;

import com.example.pmt.dto.ProjectRequest;
import com.example.pmt.model.Project;
import com.example.pmt.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService service;
    public ProjectController(ProjectService service){this.service=service;}
    @GetMapping public List<Project> all(){return service.all();}
    @GetMapping("/{id}") public Project get(@PathVariable Long id){return service.get(id);}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Project create(@Valid @RequestBody ProjectRequest r){return service.save(r,null);}
    @PutMapping("/{id}") public Project update(@PathVariable Long id,@Valid @RequestBody ProjectRequest r){return service.save(r,id);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
