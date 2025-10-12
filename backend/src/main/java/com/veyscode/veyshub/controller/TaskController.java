package com.veyscode.veyshub.controller;

import com.veyscode.veyshub.dto.TaskDto;
import com.veyscode.veyshub.entity.Task;
import com.veyscode.veyshub.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {
    
    @Autowired
    private TaskService taskService;
    
    @GetMapping
    public ResponseEntity<List<TaskDto>> getAllTasks() {
        List<TaskDto> tasks = taskService.getAllTasks();
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<TaskDto>> getTasksByProject(@PathVariable Long projectId) {
        List<TaskDto> tasks = taskService.getTasksByProject(projectId);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<TaskDto>> getTasksByStatus(@PathVariable Task.TaskStatus status) {
        List<TaskDto> tasks = taskService.getKanbanTasksByStatus(status);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/project/{projectId}/status/{status}")
    public ResponseEntity<List<TaskDto>> getTasksByProjectAndStatus(@PathVariable Long projectId, @PathVariable Task.TaskStatus status) {
        List<TaskDto> tasks = taskService.getTasksByProjectAndStatus(projectId, status);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/deadlines")
    public ResponseEntity<List<TaskDto>> getUpcomingDeadlines(@RequestParam(defaultValue = "7") int days) {
        List<TaskDto> tasks = taskService.getUpcomingDeadlines(days);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/overdue")
    public ResponseEntity<List<TaskDto>> getOverdueTasks() {
        List<TaskDto> tasks = taskService.getOverdueTasks();
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TaskDto> getTaskById(@PathVariable Long id) {
        Optional<TaskDto> task = taskService.getTaskById(id);
        return task.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<TaskDto> createTask(@Valid @RequestBody TaskDto taskDto) {
        try {
            TaskDto createdTask = taskService.createTask(taskDto);
            return ResponseEntity.status(201).body(createdTask);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TaskDto> updateTask(@PathVariable Long id, @Valid @RequestBody TaskDto taskDto) {
        Optional<TaskDto> updatedTask = taskService.updateTask(id, taskDto);
        return updatedTask.map(ResponseEntity::ok)
                         .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}/move")
    public ResponseEntity<TaskDto> moveTaskToStatus(@PathVariable Long id, @RequestParam Task.TaskStatus status) {
        try {
            TaskDto movedTask = taskService.moveTaskToStatus(id, status);
            return ResponseEntity.ok(movedTask);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/reorder")
    public ResponseEntity<Void> reorderTasks(@RequestParam Task.TaskStatus status, @RequestBody List<Long> taskIds) {
        taskService.reorderTasks(taskIds, status);
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        boolean deleted = taskService.deleteTask(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<TaskDto>> searchTasks(@RequestParam String q) {
        List<TaskDto> tasks = taskService.searchTasks(q);
        return ResponseEntity.ok(tasks);
    }
    
    @GetMapping("/stats/count")
    public ResponseEntity<Long> getTaskCount() {
        long count = taskService.getTotalTaskCount();
        return ResponseEntity.ok(count);
    }
    
    @GetMapping("/stats/count/{status}")
    public ResponseEntity<Long> getTaskCountByStatus(@PathVariable Task.TaskStatus status) {
        long count = taskService.getTaskCountByStatus(status);
        return ResponseEntity.ok(count);
    }
}
