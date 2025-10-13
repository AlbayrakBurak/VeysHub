package com.veyscode.veyshub.v1.mapper;

import com.veyscode.veyshub.v1.dto.TaskDto;
import com.veyscode.veyshub.v1.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    public TaskDto convertToDto(Task task) {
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
    public Task convertToEntity(TaskDto dto) {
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
