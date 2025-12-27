package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Task;

@Service
public interface TaskService
{
    Task createTask(Task t);
    List<Task> getAllTask();
    Task getTaskByID(Long id);
    Task updTask(Long id,Task t);
    void deleteTask(Long id);
    Task updateStatus(Long id, String status);
    List<Task> getTasksByUser(Long userId);
    // Task save(Task task);
    List<Task> getTasksByStatus(String status);
}
