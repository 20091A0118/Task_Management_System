package com.project.tool.project_management.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tool.project_management.dto.SprintRequestDTO;
import com.project.tool.project_management.model.Sprint;
import com.project.tool.project_management.service.SprintService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/sprints")
@RequiredArgsConstructor
public class SprintController {

	private final SprintService sprintService;

    @PostMapping
    @PreAuthorize("hasRole('TEAMLEAD')")
    public ResponseEntity<?> createSprint(@RequestBody SprintRequestDTO sprintDto) {
        Sprint sprint = sprintService.createSprint(sprintDto);
        return ResponseEntity.ok(sprint);
    }

    @GetMapping("/project/{projectId}")
    @PreAuthorize("hasRole('TEAMLEAD')")
    public ResponseEntity<List<SprintRequestDTO>> getSprintsByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(sprintService.getSprintsByProjectId(projectId));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('TEAMLEAD')")
    public ResponseEntity<Sprint> getSprint(@PathVariable Long id) {
        return sprintService.getSprintById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{sprintId}")
    public ResponseEntity<Sprint> updateSprint(@PathVariable Long sprintId, @RequestBody SprintRequestDTO dto) {
        Sprint updatedSprint = sprintService.updateSprint(sprintId, dto);
        return ResponseEntity.ok(updatedSprint);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('TEAMLEAD')")
    public ResponseEntity<String> deleteSprint(@PathVariable Long id) {
        sprintService.deleteSprint(id);
        return ResponseEntity.ok("Sprint deleted successfully.");
    }
}
