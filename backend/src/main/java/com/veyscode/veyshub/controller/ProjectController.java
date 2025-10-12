package com.veyscode.veyshub.controller;

import com.veyscode.veyshub.dto.ProjectDto;
import com.veyscode.veyshub.entity.Project;
import com.veyscode.veyshub.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {
    
    @Autowired
    private ProjectService projectService;
    
    @GetMapping
    public ResponseEntity<List<ProjectDto>> getAllProjects() {
        List<ProjectDto> projects = projectService.getAllProjects();
        return ResponseEntity.ok(projects);
    }
    
    @GetMapping("/company/{companyId}")
    public ResponseEntity<List<ProjectDto>> getProjectsByCompany(@PathVariable Long companyId) {
        List<ProjectDto> projects = projectService.getProjectsByCompany(companyId);
        return ResponseEntity.ok(projects);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<ProjectDto>> getProjectsByStatus(@PathVariable Project.ProjectStatus status) {
        List<ProjectDto> projects = projectService.getProjectsByStatus(status);
        return ResponseEntity.ok(projects);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<ProjectDto>> getActiveProjects() {
        List<ProjectDto> projects = projectService.getActiveProjects();
        return ResponseEntity.ok(projects);
    }
    
    @GetMapping("/overdue")
    public ResponseEntity<List<ProjectDto>> getOverdueProjects() {
        List<ProjectDto> projects = projectService.getOverdueProjects();
        return ResponseEntity.ok(projects);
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
