package com.todo.ToDo.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.todo.ToDo.models.Task;
import com.todo.ToDo.services.TaskService;

@Controller
// @RequestMapping("/tasks") //localhost:8080/tasks
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public String getTasks(Model model) {

        List<Task> tasks = taskService.getAllTasks();
        System.out.println("Tasks: " + tasks);
        model.addAttribute("tasks", tasks);
        return "tasks";
    }

    @PostMapping
    public String createTask(@RequestParam String title) {

        taskService.createTask(title);
        return "redirect:/"; // Redirect to the root URL after creating a task
    }

    @GetMapping("/{id}/delete")
    public String deleteTasks(@PathVariable long id) {

        taskService.deleteTask(id);
        System.out.println("Tasks Deleted : " + id);
        return "redirect:/"; // Redirect to the root URL after deleting a task
    }

    @GetMapping("/{id}/toggle")
    public String toggleTasks(@PathVariable long id) {

        taskService.toggleTask(id);
       
        return "redirect:/";
    }

}
