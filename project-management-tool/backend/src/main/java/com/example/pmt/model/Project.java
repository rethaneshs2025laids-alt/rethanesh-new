package com.example.pmt.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "projects")
public class Project {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120)
    private String name;
    @Column(length = 1000)
    private String description;
    @Column(nullable = false, length = 100)
    private String owner;
    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private ProjectStatus status = ProjectStatus.ACTIVE;
    private LocalDate startDate;
    private LocalDate endDate;

    public Project() {}
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public String getOwner(){return owner;} public void setOwner(String owner){this.owner=owner;}
    public ProjectStatus getStatus(){return status;} public void setStatus(ProjectStatus status){this.status=status;}
    public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate startDate){this.startDate=startDate;}
    public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate endDate){this.endDate=endDate;}
}
