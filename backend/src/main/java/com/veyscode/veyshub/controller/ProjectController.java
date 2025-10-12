package com.veyscode.veyshub.controller;

import com.veyscode.veyshub.dto.ProjectDto;
import com.veyscode.veyshub.entity.Project;
import com.veyscode.veyshub.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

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
    public ResponseEntity<ProjectDto> getProjectById(@PathVariable Long id) {
        Optional<ProjectDto> project = projectService.getProjectById(id);
        return project.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<ProjectDto> createProject(@Valid @RequestBody ProjectDto projectDto) {
        try {
            ProjectDto createdProject = projectService.createProject(projectDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdProject);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ProjectDto> updateProject(@PathVariable Long id, @Valid @RequestBody ProjectDto projectDto) {
        Optional<ProjectDto> updatedProject = projectService.updateProject(id, projectDto);
        return updatedProject.map(ResponseEntity::ok)
                           .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        boolean deleted = projectService.deleteProject(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<ProjectDto>> searchProjects(@RequestParam String q) {
        List<ProjectDto> projects = projectService.searchProjects(q);
        return ResponseEntity.ok(projects);
    }
    
    @GetMapping("/stats/count")
    public ResponseEntity<Long> getProjectCount() {
        long count = projectService.getTotalProjectCount();
        return ResponseEntity.ok(count);
    }
    
    @GetMapping("/stats/count/{status}")
    public ResponseEntity<Long> getProjectCountByStatus(@PathVariable Project.ProjectStatus status) {
        long count = projectService.getProjectCountByStatus(status);
        return ResponseEntity.ok(count);
    }
}
