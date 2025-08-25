package com.project.tool.project_management.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.project.tool.project_management.model.Sprint;

public interface SprintRepository extends JpaRepository<Sprint, Long> {
	
	@EntityGraph(attributePaths = {
            "tasks",
            "tasks.createdBy",
            "tasks.createdBy.profile",
            "tasks.createdBy.roles"
    })
    List<Sprint> findByProjectId(Long projectId);

    // Also override findById to avoid lazy problems in getSprintById
    @Override
    @EntityGraph(attributePaths = {
            "tasks",
            "tasks.createdBy",
            "tasks.createdBy.profile",
            "tasks.createdBy.roles"
    })
    Optional<Sprint> findById(Long id);
}
