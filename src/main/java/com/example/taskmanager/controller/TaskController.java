package com.example.taskmanager.controller;


import com.example.taskmanager.entity.Task;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController //@Controller and @ResponseBody
@RequestMapping("/api/v1/tasks")//localhot:8080/api/v1/tasks
public class TaskController {
    //Temoporary in-memory task list
    private List<Task> tasks = new ArrayList<>();
    private Long nextId = 1L;
    @GetMapping
    public List<Task> getAllTasks()
    {
        return tasks;
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id){
        return tasks.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Task createTask(@RequestBody Task task){
        task.setId(nextId++);
        task.setCreatedAt(LocalDateTime.now());
        task.setCompleted(false);
        tasks.add(task);

        return task;
    }
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task updatedtask) {
        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            if (task.getId().equals(id)) {
                updatedtask.setId(id);
                updatedtask.setCreatedAt(task.getCreatedAt());
                tasks.set(i, updatedtask);
                return updatedtask;
            }
        }
        return null;
    }
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id){
        tasks.removeIf(task -> task.getId().equals(id));
    }
    /*
    * 200 ok - Successful GET, PUT , DELETE
    * 201 Created - Successful POST ( we should return this)
    * 404 Not Found - Resource doesn't exist
    *400 Bad Request - Invalid data
    * */
}

