package com.project.tool.project_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.project.tool.project_management.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {

	@EntityGraph(attributePaths = {"createdBy", "createdBy.profile", "createdBy.roles"})
	@Query("select t from Task t where t.sprint.id = :sprintId")
	List<Task> findBySprintId(Long sprintId);

	List<Task> findByAssignedTo(String username);

    // Find all tasks pending confirmation
    List<Task> findByIsCompletedTrueAndIsConfirmedFalse();

 // Find all tasks which are completed
	List<Task> findByIsCompletedTrueAndIsConfirmedTrue();
}