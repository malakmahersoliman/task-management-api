package com.example.taskmanager.service;


import com.example.taskmanager.entity.Task;
import com.example.taskmanager.repository.TaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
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
        return taskRepository.findById(id).orElse(null);
    }

    @Transactional
    public Task createTask(Task task) {
        task.setId(null);
        task.setCompleted(false);

        return taskRepository.save(task);
    }

    @Transactional
    public Task updateTask(Long id, Task updatedTask){
        Task savedTask = getTaskById(id);
        if (savedTask == null){
            return  null;
        }
        savedTask.setTitle(updatedTask.getTitle());
        savedTask.setDescription(updatedTask.getDescription());
        savedTask.setCompleted(updatedTask.isCompleted());

        return taskRepository.save(savedTask);
    }
    @Transactional
    public boolean deleteTask(Long id){
        Task task = getTaskById(id);
        if (task == null){
            return false;
        }
        taskRepository.delete(task);
       return true;
    }
    public List<Task> getCompletedTasks(Boolean completed){
        return taskRepository.findByCompleted(completed);
    }
    public List<Task> searchTasks(String title){
        return taskRepository.findByTitleContainingIgnoreCase(title);
    }
}