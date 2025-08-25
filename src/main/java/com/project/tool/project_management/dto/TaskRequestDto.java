package com.project.tool.project_management.dto;

import com.project.tool.project_management.model.Task;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TaskRequestDto {

	private Long id;
	private String taskName;
	private int duration;
	private boolean completed;
	private boolean confirmed;
	private Long assignedToId;
	private String assignedTo;

	// Constructor
	public TaskRequestDto(Task task) {
		this.id = task.getId();
		this.taskName = task.getTaskName();
		this.duration = task.getDuration();
		this.completed = task.isCompleted();
		this.confirmed = task.isConfirmed();
		this.assignedToId = task.getAssignedTo() != null ? task.getId() : null;
		this.assignedTo = task.getAssignedTo() != null ? task.getAssignedTo() : "Unassigned";
	}
}
