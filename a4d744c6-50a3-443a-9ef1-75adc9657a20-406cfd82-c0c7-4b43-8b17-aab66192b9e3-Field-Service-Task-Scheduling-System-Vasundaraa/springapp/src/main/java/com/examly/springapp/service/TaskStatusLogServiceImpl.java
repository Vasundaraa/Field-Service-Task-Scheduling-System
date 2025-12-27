package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.repository.TaskStatusLogRepository;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService
{
    private final TaskStatusLogRepository tslRepo;

    public TaskStatusLogServiceImpl(TaskStatusLogRepository tslRepo) {
        this.tslRepo = tslRepo;
    }

    @Override 
    public TaskStatusLog create(TaskStatusLog log) 
    {
        return tslRepo.save(log);
    }
    @Override 
    public List getAll() 
    { 
        return tslRepo.findAll(); 
    } 
    @Override 
    public Optional getById(Long id) 
    { 
        return tslRepo.findById(id); 
    }
    @Override 
    public List getByTaskId(Long taskId) 
    { 
        return tslRepo.findByTask_Id(taskId); 
    } 
    @Override 
    public List getByOldStatus(String oldStatus) 
    { 
        return tslRepo.findByOldStatus(oldStatus); 
    } 
}
