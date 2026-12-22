package com.example.taskmanager.exception;

import jakarta.persistence.EntityNotFoundException;

public class TaskNotFoundException extends RuntimeException {

    public TaskNotFoundException(String message) {
        super(message);
    }
}


