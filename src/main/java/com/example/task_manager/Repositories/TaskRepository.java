package com.example.task_manager.Repositories;

import com.example.task_manager.Models.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Integer> {
}