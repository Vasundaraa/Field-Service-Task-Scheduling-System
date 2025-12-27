package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.repository.TaskAssignmentRepository;

@Service
public class TaskAssignmentServiceImpl implements TaskAssignmentService
{
    private final TaskAssignmentRepository taRepo;

    public TaskAssignmentServiceImpl(TaskAssignmentRepository taRepo) {
        this.taRepo = taRepo;
    }
    public List<TaskAssignment> getAssignmentsByUserId(Long userId) {
        return taRepo.findByUser_Id(userId);
    }    
}
