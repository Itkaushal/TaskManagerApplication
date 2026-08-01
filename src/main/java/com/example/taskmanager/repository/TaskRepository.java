package com.example.taskmanager.repository;

import com.example.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Spring Data JPA auto-generates the query from method name
    List<Task> findByStatus(String status);

    List<Task> findByTitleContainingIgnoreCase(String keyword);
}
