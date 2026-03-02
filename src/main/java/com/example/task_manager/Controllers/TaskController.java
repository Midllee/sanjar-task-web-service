package com.example.task_manager.Controllers;

import com.example.task_manager.Models.Task;
import com.example.task_manager.Services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/task")
public class TaskController {
    public record TaskRequest(String name, String description) {}
    private final TaskService taskService;

    @GetMapping("/get/{id}")
    public Task getTask(@PathVariable(name = "id") Integer id) {
        return taskService.getTask(id);
    }

    // localhost:8080/task/add
    @PostMapping("/add")
    public String addTask(@RequestBody TaskRequest request) {
        Task task = Task.builder()
                .name(request.name)
                .description(request.description)
                .build();
        task.setIsComplete(false);
        return taskService.addTask(task);
    }
}