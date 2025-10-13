package com.veyscode.veyshub.v1.service;

import com.veyscode.veyshub.v1.dto.TaskDto;
import com.veyscode.veyshub.v1.entity.Project;
import com.veyscode.veyshub.v1.entity.Task;
import com.veyscode.veyshub.common.exception.TaskNotFoundException;
import com.veyscode.veyshub.v1.mapper.TaskMapper;
import com.veyscode.veyshub.v1.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class TaskService {
    
    public TaskService(TaskRepository taskRepository, ProjectService projectService, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.projectService = projectService;
        this.taskMapper = taskMapper;

    }
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    private final ProjectService projectService;
    @Transactional(readOnly = true)
    public List<TaskDto> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(taskMapper::convertToDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public List<TaskDto> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectId(projectId)
                .stream()
                .map(taskMapper::convertToDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public List<TaskDto> getTasksByStatus(Task.TaskStatus status) {
        return taskRepository.findByStatus(status)
                .stream()
                .map(taskMapper::convertToDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public List<TaskDto> getTasksByProjectAndStatus(Long projectId, Task.TaskStatus status) {
        return taskRepository.findByProjectIdAndStatus(projectId, status)
                .stream()
                .map(taskMapper::convertToDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public List<TaskDto> getKanbanTasksByStatus(Task.TaskStatus status) {
        return taskRepository.findByStatusOrderByPosition(status)
                .stream()
                .map(taskMapper::convertToDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public List<TaskDto> getUpcomingDeadlines(int days) {
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(days);
        
        return taskRepository.findTasksDueBetween(startDate, endDate)
                .stream()
                .map(taskMapper::convertToDto)
                .sorted((t1, t2) -> {
                    if (t1.getDueDate() == null && t2.getDueDate() == null) return 0;
                    if (t1.getDueDate() == null) return 1;
                    if (t2.getDueDate() == null) return -1;
                    return t1.getDueDate().compareTo(t2.getDueDate());
                })
                .limit(3)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public List<TaskDto> getOverdueTasks() {
        return taskRepository.findOverdueTasks(LocalDate.now())
                .stream()
                .map(taskMapper::convertToDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public TaskDto getTaskById(Long id) {
        return taskMapper.convertToDto(findTask(id));
    }
    @Transactional
    public TaskDto createTask(TaskDto taskDto) {
        Project project = projectService.findProject(taskDto.getProjectId());
        
        Task task = taskMapper.convertToEntity(taskDto);
        task.setProject(project);
        
        // Set position for Kanban board
        if (task.getPosition() == null) {
            task.setPosition(getNextPositionForStatus(task.getStatus()));
        }
        
        Task savedTask = taskRepository.save(task);
        return taskMapper.convertToDto(savedTask);
    }
    @Transactional
    public TaskDto updateTask(Long id, TaskDto taskDto) {
        Task task = findTask(id);

        Project project;
                    // Update project if changed
        if (!task.getProject().getId().equals(taskDto.getProjectId())) {
            project = projectService.findProject(taskDto.getProjectId());
        }
        else {
            project = task.getProject();
        }
                     task.updateFromDto(taskDto,project);
        Task updatedTask =taskRepository.save(task);
        return taskMapper.convertToDto(updatedTask);

    }
    @Transactional
    public void deleteTask(Long id) {
     Task task =   findTask(id);
     taskRepository.delete(task);
    }
    @Transactional
    public TaskDto moveTaskToStatus(Long taskId, Task.TaskStatus newStatus) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + taskId));
        
        task.setStatus(newStatus);
        task.setPosition(getNextPositionForStatus(newStatus));
        
        Task updatedTask = taskRepository.save(task);
        return taskMapper.convertToDto(updatedTask);
    }
    @Transactional
    public void reorderTasks(List<Long> taskIds, Task.TaskStatus status) {
        for (int i = 0; i < taskIds.size(); i++) {
            Optional<Task> taskOpt = taskRepository.findById(taskIds.get(i));
            if (taskOpt.isPresent()) {
                Task task = taskOpt.get();
                task.setStatus(status);
                task.setPosition(i + 1);
                taskRepository.save(task);
            }
        }
    }
    @Transactional(readOnly = true)
    public List<TaskDto> searchTasks(String searchTerm) {
        return taskRepository.findByTitleContainingIgnoreCase(searchTerm)
                .stream()
                .map(taskMapper::convertToDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public long getTaskCountByStatus(Task.TaskStatus status) {
        return taskRepository.countByStatus(status);
    }
    @Transactional(readOnly = true)
    public long getTotalTaskCount() {
        return taskRepository.count();
    }
    
    private Integer getNextPositionForStatus(Task.TaskStatus status) {
        List<Task> tasks = taskRepository.findByStatusOrderByPosition(status);
        return tasks.isEmpty() ? 1 : tasks.size() + 1;
    }


    
    // Helper methods
     public Task findTask(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
  }
}
