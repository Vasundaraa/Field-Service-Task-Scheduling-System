package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Task;
import com.examly.springapp.repository.TaskRepository;

@Service
public class TaskServiceImpl implements TaskService
{
        private final TaskRepository tRepo;

    public TaskServiceImpl(TaskRepository tRepo) {
        this.tRepo = tRepo;
    }
    
    public Task createTask(Task t)
    {
        return tRepo.save(t);
    }
    public List<Task> getAllTask()
    {
        List<Task> t=tRepo.findAll();
        if (t.isEmpty()) 
        {
            throw new RuntimeException("Task not found");
        }
        else
        {
            return t;
        }
    }
    public Task getTaskByID(Long id)
    {
        return tRepo.findById(id).orElseThrow(()->new RuntimeException("not found"));
    }
    public Task updTask(Long id,Task t)
    {
        Task exiTask=tRepo.findById(id).orElseThrow(()->new RuntimeException("Task not found"));

        exiTask.setTitle(t.getTitle());
        exiTask.setDescription(t.getDescription());
        exiTask.setDueDate(t.getDueDate());
        exiTask.setPriority(t.getPriority());
        exiTask.setStatus(t.getStatus());
        return tRepo.save(exiTask);
    }
    public void deleteTask(Long id)
    {
        if(!tRepo.existsById(id))
        {
            throw new RuntimeException("Task not found");
        }
        tRepo.deleteById(id);
    }
    public Task updateStatus(Long id, String status) {
    Task task = tRepo.findById(id).orElseThrow();
    task.setStatus(status);
    return tRepo.save(task);
}
    public List<Task> getTasksByUser(Long userId) {
        return tRepo.findByCreatedBy_Id(userId);
    }
    // public Task save(Task task) {
    //     return tRepo.save(task);
    // }
    public List<Task> getTasksByStatus(String status) {
        return tRepo.findByStatus(status);
    }

}
