package com.example.taskmanager.service;


import com.example.taskmanager.entity.Task;
import com.example.taskmanager.exception.TaskNotFoundException;
import com.example.taskmanager.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;


    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    public List<Task> findAllTasks() {

        return taskRepository.findAll();
    }
    public Task getTaskById(Long id) {

        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found with ID: " + id));
    }

    @Transactional
    public Task createTask(Task task) {
        task.setId(null);
        task.setCompleted(false);

        return taskRepository.save(task);
    }

    @Transactional
    public Task updateTask(Long id, Task updatedTask){
        Task savedTask =  getTaskById(id);
        savedTask.setTitle(updatedTask.getTitle());
        savedTask.setDescription(updatedTask.getDescription());
        savedTask.setCompleted(updatedTask.isCompleted());

        return taskRepository.save(savedTask);
    }
    @Transactional
    public void deleteTask(Long id){
        Task task = getTaskById(id);
        taskRepository.delete(task);

    }
    public List<Task> getCompletedTasks(Boolean completed){
        return taskRepository.findByCompleted(completed);
    }
    public List<Task> searchTasks(String title){
        return taskRepository.findByTitleContainingIgnoreCase(title);
    }
}