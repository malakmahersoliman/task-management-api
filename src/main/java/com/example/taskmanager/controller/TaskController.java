package com.example.taskmanager.controller;


import com.example.taskmanager.entity.Task;
import com.example.taskmanager.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


//import java.time.LocalDateTime;
//import java.util.ArrayList;


@RestController //@Controller and @ResponseBody
@RequestMapping("/api/v1/tasks")//localhot:8080/api/v1/tasks
public class TaskController {
    //Temoporary in-memory task list
//    private List<Task> tasks = new ArrayList<>();
//    private Long nextId = 1L;

    private final TaskService taskService;
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    @GetMapping
    public List<Task> getAllTasks() {
       // return taskRepository.findAll();
        return taskService.findAllTasks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id){
//        return tasks.stream()
//                .filter(task -> task.getId().equals(id))
//                .findFirst()
//                .orElse(null);
//        return tasks.stream()
//                .filter(task -> task.getId().equals(id))
//                .findFirst()
//                .orElse(null);
        //return taskRepository.findById(id).orElse(null);
        Task task = taskService.getTaskById(id);

        if (task == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(task);
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task){
//        task.setId(nextId++);
//        task.setCreatedAt(LocalDateTime.now());
//        task.setCompleted(false);
//        tasks.add(task);
//
//        return task;
//        task.setId(null);
//        task.setCompleted(false);
//        return taskRepository.save(task);
        Task savedTask = taskService.createTask(task);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedTask);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id,
                           @RequestBody Task updatedTask) {
//        for (int i = 0; i < tasks.size(); i++) {
//            Task task = tasks.get(i);
//            if (task.getId().equals(id)) {
//                updatedtask.setId(id);
//                updatedtask.setCreatedAt(task.getCreatedAt());
//                tasks.set(i, updatedtask);
//                return updatedtask;
//            }
//        }
//        return null;

        Task result = taskService.updateTask(id, updatedTask);
        if (result == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){

//        tasks.removeIf(task -> task.getId().equals(id));
//        taskRepository.deleteById(id);

        boolean result = taskService.deleteTask(id);

        if (result) {
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.notFound().build();
    }
    @GetMapping("/completed/{completed}")
    public List<Task> getCompletedTasks(
            @PathVariable Boolean completed){
       // return taskRepository.findByCompleted(completed);
        return taskService.getCompletedTasks(completed);
    }
    @GetMapping("/search")
    public  List<Task> searchTask(@RequestParam String title){
       // return taskRepository.findByTitleContainingIgnoreCase(title);
        return taskService.searchTasks(title);

    }
    /*
    * 200 ok - Successful GET, PUT , DELETE
    * 201 Created - Successful POST ( we should return this)
    * 404 Not Found - Resource doesn't exist
    *400 Bad Request - Invalid data
    * */
}

