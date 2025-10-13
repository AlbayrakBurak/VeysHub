package com.veyscode.veyshub.v1.controller;

import com.veyscode.veyshub.v1.dto.TaskDto;
import com.veyscode.veyshub.v1.entity.Task;
import com.veyscode.veyshub.v1.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    private final TaskService taskService;

    @GetMapping
    public List<TaskDto> getAllTasks() {
       return taskService.getAllTasks();
    }

    @GetMapping("/project/{projectId}")
    public List<TaskDto> getTasksByProject(@PathVariable Long projectId) {
      return taskService.getTasksByProject(projectId);
    }

    @GetMapping("/status/{status}")
    public List<TaskDto> getTasksByStatus(@PathVariable Task.TaskStatus status) {
      return taskService.getKanbanTasksByStatus(status);

    }

    @GetMapping("/project/{projectId}/status/{status}")
    public List<TaskDto> getTasksByProjectAndStatus(@PathVariable Long projectId, @PathVariable Task.TaskStatus status) {
        return taskService.getTasksByProjectAndStatus(projectId, status);

    }

    @GetMapping("/deadlines")
    public List<TaskDto> getUpcomingDeadlines(@RequestParam(defaultValue = "7") int days) {
        return taskService.getUpcomingDeadlines(days);
    }

    @GetMapping("/overdue")
    public List<TaskDto> getOverdueTasks() {
      return taskService.getOverdueTasks();

    }

    @GetMapping("/{id}")
    public TaskDto getTaskById(@PathVariable Long id) {
       return  taskService.getTaskById(id);
    }
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public TaskDto createTask(@Valid @RequestBody TaskDto taskDto) {
       return  taskService.createTask(taskDto);
    }

    @PutMapping("/{id}")
    public TaskDto updateTask(@PathVariable Long id, @Valid @RequestBody TaskDto taskDto) {
        return taskService.updateTask(id, taskDto);
    }

    @PutMapping("/{id}/move")
    public TaskDto moveTaskToStatus(@PathVariable Long id, @RequestParam Task.TaskStatus status) {
        return taskService.moveTaskToStatus(id, status);
    }

    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/reorder")
    public void reorderTasks(@RequestParam Task.TaskStatus status, @RequestBody List<Long> taskIds) {
        taskService.reorderTasks(taskIds, status);

    }
    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    @GetMapping("/search")
    public List<TaskDto> searchTasks(@RequestParam String q) {
       return taskService.searchTasks(q);
    }

    @GetMapping("/stats/count")
    public Long getTaskCount() {
       return taskService.getTotalTaskCount();
    }

    @GetMapping("/stats/count/{status}")
    public Long getTaskCountByStatus(@PathVariable Task.TaskStatus status) {
        return taskService.getTaskCountByStatus(status);
    }
}
