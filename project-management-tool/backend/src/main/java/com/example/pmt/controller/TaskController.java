package com.example.pmt.controller;

import com.example.pmt.dto.TaskRequest;
import com.example.pmt.model.Task;
import com.example.pmt.model.TaskStatus;
import com.example.pmt.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;
    public TaskController(TaskService service){this.service=service;}
    @GetMapping public List<Task> all(@RequestParam(required=false) Long projectId,
        @RequestParam(required=false) String status,@RequestParam(required=false) String priority,
        @RequestParam(required=false) String search){return service.all(projectId,status,priority,search);}
    @GetMapping("/{id}") public Task get(@PathVariable Long id){return service.get(id);}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Task create(@Valid @RequestBody TaskRequest r){return service.save(r,null);}
    @PutMapping("/{id}") public Task update(@PathVariable Long id,@Valid @RequestBody TaskRequest r){return service.save(r,id);}
    @PatchMapping("/{id}/status") public Task status(@PathVariable Long id,@RequestBody Map<String,String> body){
        return service.changeStatus(id,TaskStatus.valueOf(body.get("status")));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){service.delete(id);}
}
