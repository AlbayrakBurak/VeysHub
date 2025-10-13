package com.veyscode.veyshub.v1.controller;

import com.veyscode.veyshub.v1.dto.ProjectDto;
import com.veyscode.veyshub.v1.entity.Project;
import com.veyscode.veyshub.v1.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {
    
    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }
    private final ProjectService projectService;
    
    @GetMapping
    public List<ProjectDto> getAllProjects() {
        return projectService.getAllProjects();
    }
    
    @GetMapping("/company/{companyId}")
    public List<ProjectDto> getProjectsByCompany(@PathVariable Long companyId) {
        return projectService.getProjectsByCompany(companyId);
    }
    
    @GetMapping("/status/{status}")
    public List<ProjectDto> getProjectsByStatus(@PathVariable Project.ProjectStatus status) {
        return projectService.getProjectsByStatus(status);
    }
    
    @GetMapping("/active")
    public List<ProjectDto> getActiveProjects() {
        return projectService.getActiveProjects();
    }
    
    @GetMapping("/overdue")
    public List<ProjectDto> getOverdueProjects() {
        return projectService.getOverdueProjects();
    }
    
    @GetMapping("/{id}")
    public ProjectDto getProjectById(@PathVariable Long id) {
        return projectService.getProjectById(id);

    }
    
    @PostMapping
    public ProjectDto createProject(@Valid @RequestBody ProjectDto projectDto) {

     return projectService.createProject(projectDto);

    }
    
    @PutMapping("/{id}")
    public ProjectDto updateProject(@PathVariable Long id, @Valid @RequestBody ProjectDto projectDto) {
        return projectService.updateProject(id, projectDto);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        boolean deleted = projectService.deleteProject(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/search")
    public List<ProjectDto> searchProjects(@RequestParam String q) {
        return  projectService.searchProjects(q);
    }
    
    @GetMapping("/stats/count")
    public Long getProjectCount() {
     return projectService.getTotalProjectCount();
    }
    
    @GetMapping("/stats/count/{status}")
    public Long getProjectCountByStatus(@PathVariable Project.ProjectStatus status) {
        return projectService.getProjectCountByStatus(status);

    }
}
