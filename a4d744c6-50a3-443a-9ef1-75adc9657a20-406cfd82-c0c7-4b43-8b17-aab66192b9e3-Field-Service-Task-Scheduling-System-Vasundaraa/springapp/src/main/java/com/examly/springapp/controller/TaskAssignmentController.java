package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.service.TaskAssignmentService;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController 
{
    private final TaskAssignmentService taSer;
    public TaskAssignmentController(TaskAssignmentService taSer) {
        this.taSer = taSer;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getAssignmentsByUser(@PathVariable Long userId) {
    List<TaskAssignment> assignments = taSer.getAssignmentsByUserId(userId);
    if (assignments.isEmpty()) {
        return ResponseEntity.status(204)
                .body("No assignments found for user id: " + userId);
    }
    return ResponseEntity.ok(assignments);
}

}
