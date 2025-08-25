package com.project.tool.project_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.tool.project_management.model.Project;


public interface ProjectRepository extends JpaRepository<Project, Long> {

	List<Project> findByIsCompletedFalse();

	List<Project> findByTeamLeadIsNull();
	
	List<Project> findByTeamLeadNotNull();
}
