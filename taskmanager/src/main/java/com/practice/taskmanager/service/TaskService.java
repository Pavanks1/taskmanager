package com.practice.taskmanager.service;

import com.practice.taskmanager.model.Task;
import com.practice.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {


    //injection
    private TaskRepository taskRepository;

     public TaskService(TaskRepository taskRepository){
         this.taskRepository=taskRepository;
     }

     //get all tasks
    public List<Task>  getAllTasks(){
         return taskRepository.findAll();
    }
    //get task by id
    public Optional<Task> getTaskById(Long id){
         return taskRepository.findById(id);
    }

    //create a task

    public Task createTask(Task task){
        return taskRepository.save(task);

    }

    //update

    public Task updateTask(Long id,Task updatedTask){
         return  taskRepository.findById(id).map(task->{
             task.setTitle(updatedTask.getTitle());
             task.setDescription(updatedTask.getDescription());
             task.setStatus(updatedTask.getStatus());
             task.setDueDate(updatedTask.getDueDate());
             return taskRepository.save(task);
         }).orElseThrow(()->new RuntimeException("Task not found by id"));
    }

    public void deleteTask(Long id){
         taskRepository.deleteById(id);
    }





}
