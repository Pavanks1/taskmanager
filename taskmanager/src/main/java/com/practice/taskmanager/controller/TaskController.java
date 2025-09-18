package com.practice.taskmanager.controller;

import com.practice.taskmanager.model.Task;
import com.practice.taskmanager.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService=taskService;
    }

    //get mapping
    @GetMapping
    public List<Task> getAllTasks(){
        return taskService.getAllTasks();
    }


    //get mapping by id
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id){
        return taskService.getTaskById(id).orElseThrow(()->new RuntimeException("Id do not exist"));
    }

    //postmaping(creating )
    @PostMapping
    public Task createTask(@RequestBody Task task){
    return taskService.createTask(task);
    }

    //put mapping
    public Task updateTask(@PathVariable Long id, @RequestBody Task task){
        return taskService.updateTask(id,task);
    }

    //delete mapping
    public void deleteTask(@PathVariable Long id){
       taskService.deleteTask(id);
    }

    
}
