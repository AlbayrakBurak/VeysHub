package com.veyscode.veyshub.service;

import com.veyscode.veyshub.dto.ProjectDto;
import com.veyscode.veyshub.entity.Company;
import com.veyscode.veyshub.entity.Project;
import com.veyscode.veyshub.exception.ProjectNotFoundException;
import com.veyscode.veyshub.mapper.ProjectMapper;
import com.veyscode.veyshub.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProjectService {

    public ProjectService(ProjectRepository projectRepository, CompanyService companyService, ProjectMapper projectMapper) {
        this.projectRepository = projectRepository;
        this.companyService = companyService;
        this.projectMapper = projectMapper;
    }



    private final ProjectMapper projectMapper;
    private final ProjectRepository projectRepository;
    private final CompanyService companyService;
    
    public List<ProjectDto> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(projectMapper::toDto)
                .collect(Collectors.toList());
    }
    
    public List<ProjectDto> getProjectsByCompany(Long companyId) {
        return projectRepository.findByCompanyId(companyId)
                .stream()
                .map(projectMapper::toDto)
                .collect(Collectors.toList());
    }
    
    public List<ProjectDto> getProjectsByStatus(Project.ProjectStatus status) {
        return projectRepository.findByStatus(status)
                .stream()
                .map(projectMapper::toDto)
                .collect(Collectors.toList());
    }
    
    public List<ProjectDto> getActiveProjects() {
        return projectRepository.findActiveProjects()
                .stream()
                .map(projectMapper::toDto)
                .collect(Collectors.toList());
    }
    
    public List<ProjectDto> getOverdueProjects() {
        return projectRepository.findOverdueProjects(LocalDate.now())
                .stream()
                .map(projectMapper::toDto)
                .collect(Collectors.toList());
    }
    
    public ProjectDto getProjectById(Long id) {
        return projectMapper.toDto(findProject(id));
    }
    @Transactional
    public ProjectDto createProject(ProjectDto projectDto) {
        Company company = companyService.findCompany(projectDto.getCompanyId());
        Project project = projectMapper.toEntity(projectDto);
        project.setCompany(company);
        Project savedProject = projectRepository.save(project);
        return projectMapper.toDto(savedProject);
    }

    public ProjectDto updateProject(Long id, ProjectDto projectDto) {
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));

        Company company;
        if (!Objects.equals(project.getCompany().getId(), projectDto.getCompanyId())) {
            company = companyService.findCompany(projectDto.getCompanyId());
        } else {
            company = project.getCompany();
        }

        project.updateFromDto(projectDto, company);
        Project updatedProject = projectRepository.save(project);
        return projectMapper.toDto(updatedProject);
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
                .map(projectMapper::toDto)
                .collect(Collectors.toList());
    }
    
    public long getProjectCountByStatus(Project.ProjectStatus status) {
        return projectRepository.countByStatus(status);
    }
    
    public long getTotalProjectCount() {
        return projectRepository.count();
    }
    
    // Helper methods

    public Project findProject(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found"));
    }

}
