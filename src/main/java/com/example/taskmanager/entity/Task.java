package com.example.taskmanager.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;



@Entity
@Table(name = "tasks")
@Data  //getter , setters , tostring , equals, hashcode

@NoArgsConstructor

@AllArgsConstructor

// both create constructor

public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title cannot exceed 255 characters")
    @Column(nullable = false)
    private String title;


    @Size(max = 500, message = "Description cannot exceed 500 characters")
    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private boolean completed = false;

    @Column(name = "created_at", nullable = false,updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate(){
        createdAt = LocalDateTime.now();
    }
    /*
    * JPA specifies seven optional lifecycle events that are called:
     * before persist is called for a new entity – @PrePersist
     * after persist is called for a new entity – @PostPersist
     * before an entity is removed – @PreRemove
     * after an entity has been deleted – @PostRemove
     * before the update operation – @PreUpdate
     * after an entity is updated – @PostUpdate
     * after an entity has been loaded – @PostLoad
     * */
}
