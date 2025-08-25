package com.project.tool.project_management.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tool.project_management.model.Project;
import com.project.tool.project_management.service.ProjectService;

@RestController
@RequestMapping("/api")
public class ProjectController {

	private final ProjectService projectService;

	public ProjectController(ProjectService projectService) {
		this.projectService = projectService;
	}
	
	@PostMapping("/projects")
    @PreAuthorize("hasRole('MANAGER')")
	public ResponseEntity<Project> saveProject(@RequestBody Project project) {

		return new ResponseEntity<>(projectService.save(project), HttpStatus.CREATED);
	}
	
	@GetMapping("/projects/all")
	@PreAuthorize("hasRole('MANAGER')")
	public ResponseEntity<List<Project>> getProjects() {

		return new ResponseEntity<>(projectService.getAll(), HttpStatus.CREATED);
	}
	
	@GetMapping("/projects/pending")
	@PreAuthorize("hasRole('MANAGER')")
	public ResponseEntity<List<Project>> getPendingProjects() {

		return new ResponseEntity<>(projectService.getPendingProjects(), HttpStatus.OK);
	}
	
	@PostMapping("/projects/{projectId}/assign-team/{leadId}")
	@PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<String> assignTeam(
        @PathVariable Long projectId,
        @PathVariable Long leadId,
        @RequestBody List<Long> userIds
    ) {
        projectService.assignTeamToProject(projectId, userIds, leadId);
        return ResponseEntity.ok("Team assigned successfully");
    }
	
	@GetMapping("/projects/{projectId}/team")
	@PreAuthorize("hasRole('MANAGER')")
	public ResponseEntity<Project> getTeamForProject(@PathVariable Long projectId) {
	    Project project = projectService.getProjectWithTeam(projectId);
	    return ResponseEntity.ok(project);
	}

	@GetMapping("/projects/unassigned")
	@PreAuthorize("hasRole('MANAGER')")
	public ResponseEntity<List<Project>> getUnassignedProjects() {
	    List<Project> projects = projectService.getUnassignedProjects();
	    return ResponseEntity.ok(projects);
	}

	@GetMapping("/projects/assignedteam")
	@PreAuthorize("hasRole('MANAGER')")
	public ResponseEntity<List<Project>> getProjectTeam() {
	    List<Project> projects = projectService.getAssignedProjects();
	    return ResponseEntity.ok(projects);
	}
}
