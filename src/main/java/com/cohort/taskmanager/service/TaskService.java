package com.cohort.taskmanager.service;

import com.cohort.taskmanager.exception.TaskNotFoundException;
import com.cohort.taskmanager.model.Task;
import com.cohort.taskmanager.repository.TaskRepository;

import java.util.List;

public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(Task task) {
        if(task.getTitle() == null || task.getTitle().isBlank()) {
            throw new IllegalArgumentException("Task title is required");
        }
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task findTaskById(Long id) {
        return taskRepository.findById(id).orElseThrow( () -> new TaskNotFoundException("Task with id "
                + id + " not found"));
    }
}
