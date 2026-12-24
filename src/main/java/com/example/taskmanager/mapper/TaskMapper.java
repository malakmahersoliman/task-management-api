package com.example.taskmanager.mapper;

import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.dto.TaskResponse;
import com.example.taskmanager.entity.Task;

import java.util.List;

public class TaskMapper {
    public static Task toEntity(TaskRequest request) {
        Task task = new Task();


        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setCompleted(request.completed());

        return task;

    }
    public static TaskResponse toResponse(Task task){
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.isCompleted(),
                task.getCreatedAt()
        );
    }
    public static List<TaskResponse> toResponseList(List<Task> tasks) {
        return tasks.stream()
                .map(TaskMapper::toResponse)
                .toList();
    }
}
