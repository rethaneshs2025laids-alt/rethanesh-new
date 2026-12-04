package com.example.pmt.config;

import com.example.pmt.model.*;
import com.example.pmt.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;

@Configuration
public class SampleData {
    @Bean CommandLineRunner seed(ProjectRepository projects,TaskRepository tasks){
        return args->{
            if(projects.count()>0)return;
            Project p1=new Project();p1.setName("Website Redesign");p1.setDescription("Refresh the company website experience and improve accessibility.");p1.setOwner("Darshan");p1.setStatus(ProjectStatus.ACTIVE);p1.setStartDate(LocalDate.now().minusDays(8));p1.setEndDate(LocalDate.now().plusDays(20));projects.save(p1);
            Project p2=new Project();p2.setName("Mobile App Launch");p2.setDescription("Prepare the first release of the mobile application.");p2.setOwner("Alex Morgan");p2.setStatus(ProjectStatus.ACTIVE);p2.setStartDate(LocalDate.now().minusDays(4));p2.setEndDate(LocalDate.now().plusDays(35));projects.save(p2);
            Project p3=new Project();p3.setName("Internal Dashboard");p3.setDescription("Analytics and operations dashboard for the team.");p3.setOwner("Sam Lee");p3.setStatus(ProjectStatus.ON_HOLD);p3.setStartDate(LocalDate.now().minusDays(15));p3.setEndDate(LocalDate.now().plusDays(12));projects.save(p3);
            add(tasks,p1,"Design homepage wireframe","Create the first desktop and mobile wireframes.","Darshan",Priority.HIGH,TaskStatus.DONE,LocalDate.now().minusDays(2));
            add(tasks,p1,"Build responsive navigation","Implement responsive header and navigation menu.","Jamie Chen",Priority.MEDIUM,TaskStatus.IN_PROGRESS,LocalDate.now().plusDays(3));
            add(tasks,p1,"Accessibility review","Check keyboard navigation and color contrast.","Darshan",Priority.URGENT,TaskStatus.TODO,LocalDate.now().plusDays(6));
            add(tasks,p2,"Set up app architecture","Create the base app structure and navigation.","Alex Morgan",Priority.HIGH,TaskStatus.REVIEW,LocalDate.now().plusDays(5));
            add(tasks,p2,"Prepare launch checklist","Document release requirements.","Jamie Chen",Priority.LOW,TaskStatus.TODO,LocalDate.now().plusDays(12));
            add(tasks,p3,"Define dashboard metrics","Agree on the KPIs for the first version.","Sam Lee",Priority.MEDIUM,TaskStatus.DONE,LocalDate.now().minusDays(1));
        };
    }
    private void add(TaskRepository repo,Project p,String title,String desc,String who,Priority priority,TaskStatus status,LocalDate due){
        Task t=new Task();t.setProject(p);t.setTitle(title);t.setDescription(desc);t.setAssignee(who);t.setPriority(priority);t.setStatus(status);t.setDueDate(due);repo.save(t);
    }
}
