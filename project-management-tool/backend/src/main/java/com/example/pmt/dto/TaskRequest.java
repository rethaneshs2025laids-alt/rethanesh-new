package com.example.pmt.dto;

import com.example.pmt.model.Priority;
import com.example.pmt.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class TaskRequest {
    @NotBlank @Size(max=160) private String title;
    @Size(max=1500) private String description;
    @NotBlank @Size(max=100) private String assignee;
    @NotNull private Priority priority;
    @NotNull private TaskStatus status;
    private LocalDate dueDate;
    @NotNull private Long projectId;
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getAssignee(){return assignee;} public void setAssignee(String v){assignee=v;}
    public Priority getPriority(){return priority;} public void setPriority(Priority v){priority=v;}
    public TaskStatus getStatus(){return status;} public void setStatus(TaskStatus v){status=v;}
    public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate v){dueDate=v;}
    public Long getProjectId(){return projectId;} public void setProjectId(Long v){projectId=v;}
}
