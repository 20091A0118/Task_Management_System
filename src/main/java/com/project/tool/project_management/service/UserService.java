package com.project.tool.project_management.service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.tool.project_management.dto.ProjectDTO;
import com.project.tool.project_management.dto.UserRequest;
import com.project.tool.project_management.model.Project;
import com.project.tool.project_management.model.Role;
import com.project.tool.project_management.model.User;
import com.project.tool.project_management.repository.RoleRepository;
import com.project.tool.project_management.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	public User getUserByUsername(String username) {
		Optional<User> userOpt = userRepository.findByUsername(username);
		if(userOpt.isEmpty())
			return null;
		return userOpt.get();
	}

	public boolean usernameExists(String username) {
		return userRepository.findByUsername(username).isPresent();
	}

	// Used in Profile controller for saving profile
	public void updateUser(User user) {
		userRepository.save(user);
	}

	public User registerUser(UserRequest userRequest) {

		boolean isFirstUser = userRepository.count() == 0;

		if (usernameExists(userRequest.getUsername())) {
			throw new RuntimeException("Username already exists");
		}
		User user = new User();
		user.setUsername(userRequest.getUsername());
		user.setPassword(passwordEncoder.encode(userRequest.getPassword()));

		if (isFirstUser) {
			// First user gets ROLE_ADMIN
			Role adminRole = roleRepository.findByRoleName("ROLE_ADMIN")
					.orElseThrow(() -> new RuntimeException("ROLE_ADMIN not found"));

			user.setRoles(Collections.singleton(adminRole));
			user.setAdmin(true);
		}

		userRepository.save(user);
		return user;
	}

	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	public void assignRoleToUser(Long userId, Long roleId) {
		User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		Role role = roleRepository.findById(roleId).orElseThrow(() -> new RuntimeException("Role not found"));

		user.getRoles().add(role);

		userRepository.save(user);
	}

	@Transactional
	public void assignRoleToUser(String username, String roleName) {
		User user = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

		Role role = roleRepository.findByRoleName(roleName).orElseThrow(() -> new RuntimeException("Role not found"));

		if (!user.getRoles().contains(role)) {
			user.getRoles().add(role);
		}

		if ("ROLE_ADMIN".equals(role.getRoleName())) {
			user.setAdmin(true);
		}

		userRepository.save(user); // JPA handles the rest
	}

	public User updateUserById(long id, User user) {
		User u = userRepository.findById(id).orElseThrow(() -> new UsernameNotFoundException("USer not found"));
		if(u!=null) {
			u.setUsername(user.getUsername());
			u.setPassword(passwordEncoder.encode(user.getPassword()));
			return userRepository.save(u);
		}
		return null;
	}

	public List<ProjectDTO> getProjectsWithUsername(String username) {

		User user = this.getUserByUsername(username);
		
		return this.mapToProfileDTO(user.getProjects());
	}

	private List<ProjectDTO> mapToProfileDTO(List<Project> projects) {

		return projects.stream()
				.map(p -> new ProjectDTO(
						p.getId(),
						p.getProjectName(),
						p.getTeamSize(),
						p.getProjectDomain(),
						p.getTeamLead(),
						p.getDuration(),
						p.isCompleted(),
						p.isConfirmed(),
						p.getUsers()
						))
				.collect(Collectors.toList());
	}
}
