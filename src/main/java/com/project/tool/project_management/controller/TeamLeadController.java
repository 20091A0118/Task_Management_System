package com.project.tool.project_management.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import com.project.tool.project_management.dto.ProjectDTO;
import com.project.tool.project_management.service.UserService;

@RestController
@RequestMapping("/api")
public class TeamLeadController {

	private final UserService userService;

	public TeamLeadController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/projects/assigned/{username}")
	@PreAuthorize("hasRole('TEAMLEAD')")
	public ResponseEntity<List<ProjectDTO>> getProjectsOfUser(@PathVariable String username) {

		return ResponseEntity.ok(userService.getProjectsWithUsername(username));
	}
}
