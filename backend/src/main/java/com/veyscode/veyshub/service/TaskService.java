package com.veyscode.veyshub.service;

import com.veyscode.veyshub.dto.TaskDto;
import com.veyscode.veyshub.entity.Project;
import com.veyscode.veyshub.entity.Task;
import com.veyscode.veyshub.repository.ProjectRepository;
import com.veyscode.veyshub.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    @Autowired
    private ProjectRepository projectRepository;
    
    public List<TaskDto> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<TaskDto> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectId(projectId)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<TaskDto> getTasksByStatus(Task.TaskStatus status) {
        return taskRepository.findByStatus(status)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<TaskDto> getTasksByProjectAndStatus(Long projectId, Task.TaskStatus status) {
        return taskRepository.findByProjectIdAndStatus(projectId, status)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<TaskDto> getKanbanTasksByStatus(Task.TaskStatus status) {
        return taskRepository.findByStatusOrderByPosition(status)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<TaskDto> getUpcomingDeadlines(int days) {
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(days);
        
        return taskRepository.findTasksDueBetween(startDate, endDate)
                .stream()
                .map(this::convertToDto)
                .sorted((t1, t2) -> {
                    if (t1.getDueDate() == null && t2.getDueDate() == null) return 0;
                    if (t1.getDueDate() == null) return 1;
                    if (t2.getDueDate() == null) return -1;
                    return t1.getDueDate().compareTo(t2.getDueDate());
                })
                .limit(3)
                .collect(Collectors.toList());
    }
    
    public List<TaskDto> getOverdueTasks() {
        return taskRepository.findOverdueTasks(LocalDate.now())
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public Optional<TaskDto> getTaskById(Long id) {
        return taskRepository.findById(id)
                .map(this::convertToDto);
    }
    
    public TaskDto createTask(TaskDto taskDto) {
        Project project = projectRepository.findById(taskDto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + taskDto.getProjectId()));
        
        Task task = convertToEntity(taskDto);
        task.setProject(project);
        
        // Set position for Kanban board
        if (task.getPosition() == null) {
            task.setPosition(getNextPositionForStatus(task.getStatus()));
        }
        
        Task savedTask = taskRepository.save(task);
        return convertToDto(savedTask);
    }
    
    public Optional<TaskDto> updateTask(Long id, TaskDto taskDto) {
        return taskRepository.findById(id)
                .map(existingTask -> {
                    existingTask.setTitle(taskDto.getTitle());
                    existingTask.setDescription(taskDto.getDescription());
                    existingTask.setStatus(taskDto.getStatus());
                    existingTask.setPriority(taskDto.getPriority());
                    existingTask.setTotalCost(taskDto.getTotalCost());
                    existingTask.setQuotedPrice(taskDto.getQuotedPrice());
                    existingTask.setPaymentMade(taskDto.getPaymentMade());
                    existingTask.setAssignee(taskDto.getAssignee());
                    existingTask.setStartDate(taskDto.getStartDate());
                    existingTask.setDueDate(taskDto.getDueDate());
                    existingTask.setPosition(taskDto.getPosition());
                    
                    // Update project if changed
                    if (!existingTask.getProject().getId().equals(taskDto.getProjectId())) {
                        Project project = projectRepository.findById(taskDto.getProjectId())
                                .orElseThrow(() -> new RuntimeException("Project not found with id: " + taskDto.getProjectId()));
                        existingTask.setProject(project);
                    }
                    
                    Task updatedTask = taskRepository.save(existingTask);
                    return convertToDto(updatedTask);
                });
    }
    
    public boolean deleteTask(Long id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public TaskDto moveTaskToStatus(Long taskId, Task.TaskStatus newStatus) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + taskId));
        
        task.setStatus(newStatus);
        task.setPosition(getNextPositionForStatus(newStatus));
        
        Task updatedTask = taskRepository.save(task);
        return convertToDto(updatedTask);
    }
    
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
    
    public List<TaskDto> searchTasks(String searchTerm) {
        return taskRepository.findByTitleContainingIgnoreCase(searchTerm)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public long getTaskCountByStatus(Task.TaskStatus status) {
        return taskRepository.countByStatus(status);
    }
    
    public long getTotalTaskCount() {
        return taskRepository.count();
    }
    
    private Integer getNextPositionForStatus(Task.TaskStatus status) {
        List<Task> tasks = taskRepository.findByStatusOrderByPosition(status);
        return tasks.isEmpty() ? 1 : tasks.size() + 1;
    }
    
    // Helper methods
    private TaskDto convertToDto(Task task) {
        TaskDto dto = new TaskDto();
        dto.setId(task.getId());
        dto.setProjectId(task.getProject().getId());
        dto.setProjectName(task.getProject().getName());
        dto.setCompanyId(task.getProject().getCompany().getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus());
        dto.setPriority(task.getPriority());
        dto.setTotalCost(task.getTotalCost());
        dto.setQuotedPrice(task.getQuotedPrice());
        dto.setPaymentMade(task.getPaymentMade());
        dto.setAssignee(task.getAssignee());
        dto.setStartDate(task.getStartDate());
        dto.setDueDate(task.getDueDate());
        dto.setPosition(task.getPosition());
        dto.setCreatedAt(task.getCreatedAt());
        dto.setUpdatedAt(task.getUpdatedAt());
        return dto;
    }
    
    private Task convertToEntity(TaskDto dto) {
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus() != null ? dto.getStatus() : Task.TaskStatus.TODO);
        task.setPriority(dto.getPriority() != null ? dto.getPriority() : Task.TaskPriority.MEDIUM);
        task.setTotalCost(dto.getTotalCost());
        task.setQuotedPrice(dto.getQuotedPrice());
        task.setPaymentMade(dto.getPaymentMade());
        task.setAssignee(dto.getAssignee());
        task.setStartDate(dto.getStartDate());
        task.setDueDate(dto.getDueDate());
        task.setPosition(dto.getPosition());
        return task;
    }
}
