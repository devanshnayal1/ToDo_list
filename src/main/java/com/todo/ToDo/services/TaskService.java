package com.todo.ToDo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.todo.ToDo.models.Task;
import com.todo.ToDo.repository.TaskRepository;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public void createTask(String title) {

        Task task= new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepository.save(task);
        System.out.println("Task created: " + task);
  
    }

    public void deleteTask(long id) {
        taskRepository.deleteById(id);
        System.out.println("Task with ID " + id + " deleted.");
    }

    public void toggleTask(long id) {

        Task task = taskRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Invalid Task ID"));

        task.setCompleted(!task.isCompleted());
        taskRepository.save(task);
    }

}
