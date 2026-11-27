package com.roshan.portfolio.blog.Controller;

import com.roshan.portfolio.blog.dto.response.ProjectResponse;
import com.roshan.portfolio.blog.entity.Project;
import com.roshan.portfolio.blog.Service.ProjectService;
import com.roshan.portfolio.blog.mapper.ProjectMapper;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public Page<ProjectResponse> getAllProjects(
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.DESC
            ) Pageable pageable) {

        return projectService.getAllProjects(pageable)
                .map(ProjectMapper::toResponse);
    }

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(
            @RequestBody Project project) {

        ProjectResponse response = ProjectMapper.toResponse(
                projectService.saveProject(project)
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}")
    public ProjectResponse updateProject(
            @PathVariable Long id,
            @RequestBody Project project) {

        return ProjectMapper.toResponse(
                projectService.updateProject(id, project)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(
            @PathVariable Long id) {

        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }
}