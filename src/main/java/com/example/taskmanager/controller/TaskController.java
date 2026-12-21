package com.example.taskmanager.controller;


import com.example.taskmanager.entity.Task;
import com.example.taskmanager.repository.TaskRepository;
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

    private final TaskRepository taskRepository;
    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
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
        Task task = taskRepository.findById(id).orElse(null);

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
        task.setId(null);
        task.setCompleted(false);

        Task savedTask = taskRepository.save(task);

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
        Task savedTask = taskRepository.findById(id).orElse(null);
        if (savedTask == null){
            return ResponseEntity.notFound().build();
        }
        savedTask.setTitle(updatedTask.getTitle());
        savedTask.setDescription(updatedTask.getDescription());
        savedTask.setCompleted(updatedTask.isCompleted());

        Task result = taskRepository.save(savedTask);
        return ResponseEntity.ok(result);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){

//        tasks.removeIf(task -> task.getId().equals(id));
//        taskRepository.deleteById(id);
        Task task = taskRepository.findById(id).orElse(null);
        if (task == null){
            return ResponseEntity.notFound().build();
        }
        taskRepository.delete(task);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/completed/{completed}")
    public List<Task> getCompletedTasks(
            @PathVariable Boolean completed){
       // return taskRepository.findByCompleted(completed);
        return taskRepository.findByCompleted(completed);
    }
    @GetMapping("/search")
    public  List<Task> searchTask(@RequestParam String title){
        return taskRepository.findByTitleContainingIgnoreCase(title);
    }
    /*
    * 200 ok - Successful GET, PUT , DELETE
    * 201 Created - Successful POST ( we should return this)
    * 404 Not Found - Resource doesn't exist
    *400 Bad Request - Invalid data
    * */
}

