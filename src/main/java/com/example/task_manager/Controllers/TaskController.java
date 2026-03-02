package com.example.task_manager.Controllers;

import com.example.task_manager.Models.ApiResponse;
import com.example.task_manager.Models.Task;
import com.example.task_manager.Services.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/task")
public class TaskController {
    public record TaskRequest(String name, String description) {}
    private final TaskService taskService;

    @DeleteMapping("/delete/{id}")
    public String deleteTask(@PathVariable(name = "id") Integer id) {
        return taskService.deleteTask(id);
    }

    // localhost:8080/task/complete/600
    @PatchMapping("/complete/{id}")
    public ResponseEntity<ApiResponse> completeTask(@PathVariable(name = "id") Integer id) {
        ApiResponse response = taskService.completeTask(id);
        if (response.isSuccess())
            return ResponseEntity.status(HttpStatus.OK)
                    .body(ApiResponse.success(response.getMessage()));
        else
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(ApiResponse.error(response.getMessage()));
    }

    @GetMapping("/get/{id}")
    public Task getTask(@PathVariable(name = "id") Integer id) {
        return taskService.getTask(id);
    }

    @GetMapping("/get/all")
    public List<Task> getAllTasks() {
        return taskService.getAllTasks();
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