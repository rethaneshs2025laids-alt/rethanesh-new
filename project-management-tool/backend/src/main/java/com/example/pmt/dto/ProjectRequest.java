package com.example.pmt.dto;

import com.example.pmt.model.ProjectStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class ProjectRequest {
    @NotBlank @Size(max=120) private String name;
    @Size(max=1000) private String description;
    @NotBlank @Size(max=100) private String owner;
    @NotNull private ProjectStatus status;
    private LocalDate startDate;
    private LocalDate endDate;
    public String getName(){return name;} public void setName(String v){name=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getOwner(){return owner;} public void setOwner(String v){owner=v;}
    public ProjectStatus getStatus(){return status;} public void setStatus(ProjectStatus v){status=v;}
    public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate v){startDate=v;}
    public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate v){endDate=v;}
}
