package com.project.tool.project_management.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
public class Task {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String taskName;
	private int duration;
	//Assigned user
	private String assignedTo;

	// Track if task is marked completed by the user
	@Column(nullable = false)
	private boolean isCompleted;

	// Track if the admin has confirmed the completion
	@Column(nullable = false)
	private boolean isConfirmed;
	private String projectType;
	
	@ManyToOne
	@JoinColumn(name = "created_by_id", nullable = false)
	@JsonBackReference
	@ToString.Exclude
	private User createdBy; // Admin who created the task
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "sprint_id")
	@JsonIgnoreProperties("tasks")
	@ToString.Exclude
	private Sprint sprint;
}
