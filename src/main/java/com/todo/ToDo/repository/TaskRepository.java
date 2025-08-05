package com.todo.ToDo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.todo.ToDo.models.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
    // This interface will automatically provide CRUD operations for Task entities

}
