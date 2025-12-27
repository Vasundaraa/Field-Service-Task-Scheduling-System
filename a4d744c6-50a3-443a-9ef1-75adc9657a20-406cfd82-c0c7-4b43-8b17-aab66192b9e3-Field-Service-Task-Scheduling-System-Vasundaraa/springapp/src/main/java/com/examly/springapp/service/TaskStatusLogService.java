package com.examly.springapp.service;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.TaskStatusLog;

@Service
public interface TaskStatusLogService 
{
    TaskStatusLog create(TaskStatusLog log);
    List<TaskStatusLog> getAll();
    Optional<TaskStatusLog> getById(Long id);
    List<TaskStatusLog> getByTaskId(Long taskId);
    List<TaskStatusLog> getByOldStatus(String oldStatus);
}
