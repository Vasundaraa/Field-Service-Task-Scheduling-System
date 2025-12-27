package com.examly.springapp.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.service.TaskStatusLogService;


@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController
{
    private final TaskStatusLogService tslSer;

    public TaskStatusLogController(TaskStatusLogService tslSer) {
        this.tslSer = tslSer;
    }
    
    @PostMapping
    public ResponseEntity<TaskStatusLog> create(@RequestBody TaskStatusLog log) {
        TaskStatusLog saved = tslSer.create(log);
        return ResponseEntity.created(URI.create("/api/status-logs/" + saved.getId())).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAll() {
        return ResponseEntity.ok(tslSer.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getById(@PathVariable Long id) {
        return tslSer.getById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getByTask(@PathVariable Long taskId) {
        return ResponseEntity.ok(tslSer.getByTaskId(taskId));
    }

    @GetMapping("/old/{oldStatus}")
    public ResponseEntity<?> getByOldStatus(@PathVariable String oldStatus) {
        List<TaskStatusLog> logs = tslSer.getByOldStatus(oldStatus);
        if (logs.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No logs found with oldStatus: " + oldStatus);
        }
        return ResponseEntity.ok(logs);
    }
}
