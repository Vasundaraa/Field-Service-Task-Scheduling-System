package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.TaskAssignment;

@Service
public interface TaskAssignmentService 
{
    List<TaskAssignment> getAssignmentsByUserId(Long userId);
}
