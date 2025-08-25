package com.project.tool.project_management.dto;

import java.util.List;
import java.util.stream.Collectors;

import com.project.tool.project_management.model.Project;
import com.project.tool.project_management.model.Task;
import com.project.tool.project_management.model.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SprintRequestDTO {

	private Long projectId;
    private int sprintNumber;
    private String sprintName;
    private String teamLead;
    private String projectName;
    private List<TaskRequestDto> tasks;
    private ProjectDTO project;
	public SprintRequestDTO(Long projectId, int sprintNumber, String sprintName, String teamLead, String projectName,
			List<Task> tasks, Project project) {
		super();
		this.projectId = projectId;
		this.sprintNumber = sprintNumber;
		this.sprintName = sprintName;
		this.teamLead = teamLead;
		this.projectName = projectName;
		this.tasks = mapToTaskDTO(tasks);
		this.project = mapToProjectDTO(project);
	}
	private ProjectDTO mapToProjectDTO(Project project) {
		
		return ProjectDTO.builder()
				.projectName(project.getProjectName())
				.duration(project.getDuration())
				.isCompleted(project.isCompleted())
				.isConfirmed(project.isConfirmed())
				.projectDomain(project.getProjectDomain())
				.teamLead(project.getTeamLead())
				.teamSize(project.getTeamSize())
				.users(project.getUsers())
				.build();
	}
	
	private List<TaskRequestDto> mapToTaskDTO(List<Task> tasks) {

		return tasks.stream()
				.map(t -> new TaskRequestDto(t))
				.collect(Collectors.toList());
	}
    
}
