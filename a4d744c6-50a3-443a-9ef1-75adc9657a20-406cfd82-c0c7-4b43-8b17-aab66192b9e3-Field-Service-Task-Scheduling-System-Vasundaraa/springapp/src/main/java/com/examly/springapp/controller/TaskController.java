package com.examly.springapp.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Task;
import com.examly.springapp.service.TaskService;

@RestController
@RequestMapping
public class TaskController 
{
    private final TaskService tSer;

    public TaskController(TaskService tSer) {
        this.tSer = tSer;
    }
    @PostMapping("/api/tasks")
    public ResponseEntity<Task> createtask(@RequestBody Task task)
    {
        try
        {
            Task t=tSer.createTask(task);
            return ResponseEntity.status(HttpStatus.OK).body(t);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping("/api/tasks")
    public ResponseEntity<List<Task>> getAllTasks()
    {
        try
        {
            List<Task>t=tSer.getAllTask();
            return ResponseEntity.status(HttpStatus.OK).body(t);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
    }
    @GetMapping(value = "/api/tasks/{id}", produces = "application/json")
    public ResponseEntity<Task> getTaskByIdJson(@PathVariable Long id) 
    {
        return ResponseEntity.ok(tSer.getTaskByID(id));
    }
    @GetMapping(value = "/api/tasks/{id}", produces = "text/plain")
    public ResponseEntity<String> getTaskByIdText(@PathVariable Long id)
    {
        return ResponseEntity.ok(tSer.getTaskByID(id).toString());
    }
    @GetMapping("/api/tasks/{id}")
    public ResponseEntity<String> getTasksById(@PathVariable Long id)
    {
        try
        {
            Task t=tSer.getTaskByID(id);
            return ResponseEntity.status(HttpStatus.OK).body(t.toString());
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task not found with id "+id);
        }
        
    }
    @PutMapping("/api/tasks/{id}")
    public ResponseEntity<Task> updTask(@PathVariable Long id,@RequestBody Task task)
    {
        try
        {
            Task updtask=tSer.updTask(id,task);
            return ResponseEntity.status(HttpStatus.OK).body(updtask);
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @DeleteMapping("/api/tasks/{id}")
    public ResponseEntity<Void> deletetask(@PathVariable Long id)
    {
        try
        {
            tSer.deleteTask(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        catch(RuntimeException e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @PutMapping("/api/tasks/{id}/status")
    public ResponseEntity<Task> updateStatus(@PathVariable Long id,@RequestParam String status)
    {
        try
        {
            Task t = tSer.updateStatus(id, status);
            return ResponseEntity.status(HttpStatus.OK).body(t);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @GetMapping("/api/tasks/user/{userId}")
    public ResponseEntity<List<Task>> getTasksByUser(@PathVariable Long userId) 
    {
        try 
        {
            List<Task> tasks = tSer.getTasksByUser(userId);
            return ResponseEntity.status(HttpStatus.OK).body(tasks);
        }
        catch (Exception e) 
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/api/tasks/status/{status}")
    public ResponseEntity<?> getTasksByStatus(@PathVariable String status) 
    {
        try 
        {
            List<Task> tasks = tSer.getTasksByStatus(status);
            if (tasks.isEmpty()) 
            {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No tasks found with status: UNKNOWN_STATUS");
            }
            return ResponseEntity.status(HttpStatus.OK).body(tasks);
        }
        catch (Exception e) 
        {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/api/tasks/status")
    public ResponseEntity<?> getTasksByStatusMissing() 
    {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No tasks found with status: UNKNOWN_STATUS");
    }

}
