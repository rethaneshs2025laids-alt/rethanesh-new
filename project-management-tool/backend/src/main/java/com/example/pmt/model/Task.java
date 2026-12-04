package com.example.pmt.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tasks")
public class Task {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 160)
    private String title;
    @Column(length = 1500)
    private String description;
    @Column(nullable = false, length = 100)
    private String assignee;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private Priority priority = Priority.MEDIUM;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private TaskStatus status = TaskStatus.TODO;
    private LocalDate dueDate;
    @ManyToOne(fetch = FetchType.EAGER) @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    public Task() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public String getAssignee(){return assignee;} public void setAssignee(String assignee){this.assignee=assignee;}
    public Priority getPriority(){return priority;} public void setPriority(Priority priority){this.priority=priority;}
    public TaskStatus getStatus(){return status;} public void setStatus(TaskStatus status){this.status=status;}
    public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate dueDate){this.dueDate=dueDate;}
    public Project getProject(){return project;} public void setProject(Project project){this.project=project;}
}
