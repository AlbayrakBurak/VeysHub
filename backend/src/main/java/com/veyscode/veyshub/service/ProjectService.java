package com.veyscode.veyshub.service;

import com.veyscode.veyshub.dto.ProjectDto;
import com.veyscode.veyshub.entity.Company;
import com.veyscode.veyshub.entity.Project;
import com.veyscode.veyshub.repository.CompanyRepository;
import com.veyscode.veyshub.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProjectService {
    
    @Autowired
    private ProjectRepository projectRepository;
    
    @Autowired
    private CompanyRepository companyRepository;
    
    public List<ProjectDto> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<ProjectDto> getProjectsByCompany(Long companyId) {
        return projectRepository.findByCompanyId(companyId)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<ProjectDto> getProjectsByStatus(Project.ProjectStatus status) {
        return projectRepository.findByStatus(status)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<ProjectDto> getActiveProjects() {
        return projectRepository.findActiveProjects()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<ProjectDto> getOverdueProjects() {
        return projectRepository.findOverdueProjects(LocalDate.now())
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public Optional<ProjectDto> getProjectById(Long id) {
        return projectRepository.findById(id)
                .map(this::convertToDto);
    }
    
    public ProjectDto createProject(ProjectDto projectDto) {
        Company company = companyRepository.findById(projectDto.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found with id: " + projectDto.getCompanyId()));
        
        Project project = convertToEntity(projectDto);
        project.setCompany(company);
        
        Project savedProject = projectRepository.save(project);
        return convertToDto(savedProject);
    }
    
    public Optional<ProjectDto> updateProject(Long id, ProjectDto projectDto) {
        return projectRepository.findById(id)
                .map(existingProject -> {
                    existingProject.setName(projectDto.getName());
                    existingProject.setDescription(projectDto.getDescription());
                    existingProject.setStartDate(projectDto.getStartDate());
                    existingProject.setEndDate(projectDto.getEndDate());
                    existingProject.setTotalCost(projectDto.getTotalCost());
                    existingProject.setQuotedPrice(projectDto.getQuotedPrice());
                    existingProject.setPaymentMade(projectDto.getPaymentMade());
                    existingProject.setAgreedPrice(projectDto.getAgreedPrice());
                    existingProject.setProposalDocument(projectDto.getProposalDocument());
                    existingProject.setStatus(projectDto.getStatus());
                    existingProject.setPriority(projectDto.getPriority());
                    existingProject.setProgressPercentage(projectDto.getProgressPercentage());
                    
                    // Update company if changed
                    if (!existingProject.getCompany().getId().equals(projectDto.getCompanyId())) {
                        Company company = companyRepository.findById(projectDto.getCompanyId())
                                .orElseThrow(() -> new RuntimeException("Company not found with id: " + projectDto.getCompanyId()));
                        existingProject.setCompany(company);
                    }
                    
                    Project updatedProject = projectRepository.save(existingProject);
                    return convertToDto(updatedProject);
                });
    }
    
    public boolean deleteProject(Long id) {
        if (projectRepository.existsById(id)) {
            projectRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public List<ProjectDto> searchProjects(String searchTerm) {
        return projectRepository.findByNameContainingIgnoreCase(searchTerm)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public long getProjectCountByStatus(Project.ProjectStatus status) {
        return projectRepository.countByStatus(status);
    }
    
    public long getTotalProjectCount() {
        return projectRepository.count();
    }
    
    // Helper methods
    private ProjectDto convertToDto(Project project) {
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
    }
    
    private Project convertToEntity(ProjectDto dto) {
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
