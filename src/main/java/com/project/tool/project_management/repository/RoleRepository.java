package com.project.tool.project_management.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.project.tool.project_management.model.Role;

public interface RoleRepository extends JpaRepository<Role, Long>  {

	Optional<Role> findByRoleName(String name);

	@Query(value = """
			SELECT r.* FROM role r
			JOIN user_role ur ON r.id = ur.role_id
			JOIN users u ON ur.user_id = u.id
			WHERE u.username = :username
			""", nativeQuery = true)
	List<Role> findRolesByUsernameNative(@Param("username") String username);

}
