package com.example.task_manager.Services;

import com.example.task_manager.Models.ApiResponse;
import com.example.task_manager.Models.Task;
import com.example.task_manager.Repositories.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;

    public ApiResponse completeTask(Integer id){
        Task task = taskRepository.findById(id).orElse(null);
        if (task == null)
            return ApiResponse.error("Таски не существует!");
        if (task.getIsComplete() == true)
            return ApiResponse.error("Таска уже была выполнена");

        task.setIsComplete(true);
        taskRepository.save(task);
        return ApiResponse.success("Таска выполнена!");
    }

    public String deleteTask(Integer id) {
        Task task = taskRepository.findById(id).orElse(null);
        if (task == null)
            return "Таски не существует!";
        taskRepository.delete(task);
        return "Таска была удалена!";
    }

    public String addTask(Task task) {
        taskRepository.save(task);
        return "Таска добавлена!";
    }

    public Task getTask(Integer id){
        return taskRepository.findById(id).orElse(new Task());
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}
