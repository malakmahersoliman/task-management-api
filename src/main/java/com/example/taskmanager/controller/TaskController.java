package com.example.taskmanager.controller;


import com.example.taskmanager.entity.Task;
import com.example.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;



@RestController //@Controller and @ResponseBody
@RequestMapping("/api/v1/tasks")//localhot:8080/api/v1/tasks
public class TaskController {

    private final TaskService taskService;
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    @GetMapping
    public List<Task> getAllTasks() {

        return taskService.findAllTasks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id){
        Task task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }

    @PostMapping
    public ResponseEntity<Task> createTask( @Valid @RequestBody Task task){
        Task savedTask = taskService.createTask(task);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedTask);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id,
                           @Valid @RequestBody Task updatedTask) {

        Task result = taskService.updateTask(id, updatedTask);
        return ResponseEntity.ok(result);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/completed/{completed}")
    public List<Task> getCompletedTasks(
            @PathVariable Boolean completed){

        return taskService.getCompletedTasks(completed);
    }
    @GetMapping("/search")
    public  List<Task> searchTask(@RequestParam String title){
        return taskService.searchTasks(title);

    }
    /*
    * 200 ok - Successful GET, PUT , DELETE
    * 201 Created - Successful POST ( we should return this)
    * 404 Not Found - Resource doesn't exist
    *400 Bad Request - Invalid data
    * */
}

