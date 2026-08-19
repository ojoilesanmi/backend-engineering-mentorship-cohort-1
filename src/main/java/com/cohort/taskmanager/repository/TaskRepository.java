package com.cohort.taskmanager.repository;

import com.cohort.taskmanager.model.Task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {

    Task save(Task task);

    List<Task> findAll();

    Optional<Task> findById(Long id);
}
