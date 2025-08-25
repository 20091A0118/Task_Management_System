package com.project.tool.project_management.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.project.tool.project_management.model.Role;
import com.project.tool.project_management.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

	// Fetches user along with roles and profile in a single query
    @EntityGraph(attributePaths = {"roles", "profile"}, type = EntityGraph.EntityGraphType.FETCH)
    Optional<User> findByUsername(String username);

	@Query("SELECT u FROM User u WHERE :role NOT MEMBER OF u.roles")
    List<User> findUsersWithoutRole(@Param("role") Role role);

	boolean existsByUsername(String username);
}
