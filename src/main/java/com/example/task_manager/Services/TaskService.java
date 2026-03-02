package com.example.task_manager.Services;

import com.example.task_manager.Models.Task;
import com.example.task_manager.Repositories.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;

    public String addTask(Task task) {
        taskRepository.save(task);
        return "Таска добавлена!";
    }

    public Task getTask(Integer id){
        return taskRepository.findById(id).orElse(new Task());
    }
}
