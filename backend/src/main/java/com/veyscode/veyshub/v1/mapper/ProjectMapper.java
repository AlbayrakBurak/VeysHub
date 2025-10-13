package com.veyscode.veyshub.v1.mapper;

import com.veyscode.veyshub.v1.dto.ProjectDto;
import com.veyscode.veyshub.v1.entity.Project;
import org.springframework.stereotype.Component;

@Component
public class ProjectMapper {
    public  ProjectDto toDto(Project project) {
        ProjectDto dto = new ProjectDto();
        dto.setId(project.getId());
        dto.setCompanyId(project.getCompany().getId());
        dto.setCompanyName(project.getCompany().getName());
        dto.setName(project.getName());
        dto.setDescription(project.getDescription());
        dto.setStartDate(project.getStartDate());
        dto.setEndDate(project.getEndDate());
        dto.setTotalCost(project.getTotalCost());
        dto.setQuotedPrice(project.getQuotedPrice());
        dto.setPaymentMade(project.getPaymentMade());
        dto.setAgreedPrice(project.getAgreedPrice());
        dto.setProposalDocument(project.getProposalDocument());
        dto.setStatus(project.getStatus());
        dto.setPriority(project.getPriority());
        dto.setProgressPercentage(project.getProgressPercentage());
        dto.setCreatedAt(project.getCreatedAt());
        dto.setUpdatedAt(project.getUpdatedAt());
        return dto;
    }  public  Project toEntity(ProjectDto dto) {
        Project project = new Project();
        project.setName(dto.getName());
        project.setDescription(dto.getDescription());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setTotalCost(dto.getTotalCost());
        project.setQuotedPrice(dto.getQuotedPrice());
        project.setPaymentMade(dto.getPaymentMade());
        project.setAgreedPrice(dto.getAgreedPrice());
        project.setProposalDocument(dto.getProposalDocument());
        project.setStatus(dto.getStatus() != null ? dto.getStatus() : Project.ProjectStatus.PLANNING);
        project.setPriority(dto.getPriority() != null ? dto.getPriority() : Project.ProjectPriority.MEDIUM);
        project.setProgressPercentage(dto.getProgressPercentage() != null ? dto.getProgressPercentage() : 0);
        return project;
    }

}
