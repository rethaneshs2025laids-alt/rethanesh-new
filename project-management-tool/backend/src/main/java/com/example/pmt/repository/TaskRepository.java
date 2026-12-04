package com.example.pmt.repository;
import com.example.pmt.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findAllByOrderByIdDesc();
    List<Task> findByProjectIdOrderByIdDesc(Long projectId);
    long countByStatus(com.example.pmt.model.TaskStatus status);
}
