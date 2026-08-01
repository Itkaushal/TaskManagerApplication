package com.example.taskmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "tasks")
@Data                  // Lombok: auto getters/setters/toString/equals
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title cannot be empty")
    @Column(nullable = false)
    private String title;

    private String description;

    // Values allowed: PENDING, IN_PROGRESS, COMPLETED
    @Column(nullable = false)
    private String status = "PENDING";

    private LocalDate dueDate;

    private LocalDate createdDate = LocalDate.now();
}
