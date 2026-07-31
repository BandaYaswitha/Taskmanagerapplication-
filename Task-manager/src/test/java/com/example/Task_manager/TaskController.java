package com.example.Task_manager;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.*;
@RestController
@RequestMapping("/tasks")
public class TaskController {
  
    public final List<Task> tasks = Arrays.asList(
            new Task(1L,"Learn Spring boot","watch tutorial and code along", false),
            new Task(2L, "Build a Project" , "Create task manager app", false),
            new Task(3L, "Deploy to cloud","put it on the internet", true)
    );
    @GetMapping
    public List<Task> getAllTasks() {
        return tasks;
    }
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable long id) {
        for (Task task : tasks) {
            if (task.getId()== (id)) {
                return task;
            }
        }
        return null; 
    }
    //POST-create new Task
    @PostMapping
    public Task createTask(@RequestBody Task newTask, int nextId) {
        System.out.println("creating task:" + newTask.getTitle());
        newTask.setId(nextId++);
        tasks.add(newTask);
        return newTask;
    }
}