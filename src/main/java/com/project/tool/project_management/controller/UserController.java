package com.project.tool.project_management.controller;

import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.project.tool.project_management.dto.ProfileDTO;
import com.project.tool.project_management.dto.UserRequest;
import com.project.tool.project_management.model.Profile;
import com.project.tool.project_management.model.Role;
import com.project.tool.project_management.model.User;
import com.project.tool.project_management.repository.RoleRepository;
import com.project.tool.project_management.repository.UserRepository;
import com.project.tool.project_management.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class UserController {

	private final UserService userService;
	private UserRepository userRepository;
	private RoleRepository roleRepository;

	@Autowired
	public UserController(UserService userService, UserRepository userRepository, RoleRepository roleRepository) {
		this.userService = userService;
		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
	}

	@PutMapping("/updateduser/{id}")
	public ResponseEntity<User> updateMyUser(@PathVariable long id, @RequestBody User user){
		return ResponseEntity.ok(userService.updateUserById(id, user));
	}
	
	@GetMapping("/user/me")
	@PreAuthorize("hasAnyRole('ADMIN', 'USER', 'MANAGER', 'TEAMLEAD')")
	public ResponseEntity<Map<String, Object>> getLoggedInUser() {
	    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	    String username = auth.getName();
	    User user = userService.getUserByUsername(username);

	    if (user == null) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
	    }

	    Map<String, Object> userData = new HashMap<>();
	    userData.put("username", user.getUsername());
	    // Explicitly map roles to a list of role names to avoid serialization issues
	    userData.put("roles", user.getRoles().stream()
	            .map(Role::getRoleName)
	            .collect(Collectors.toList()));

	    Profile profile = user.getProfile();
	    if (profile != null) {
	        ProfileDTO dto = new ProfileDTO();
	        dto.setDesignation(profile.getDesignation());
	        dto.setExperience(profile.getExperience());
	        dto.setDomain(profile.getDomain());
	        dto.setGender(profile.getGender());
	        dto.setLevel(profile.getLevel());
	        dto.setSkills(profile.getSkills());

	        if (profile.getImage() != null) {
	            String base64Image = "data:image/jpeg;base64," +
	                    Base64.getEncoder().encodeToString(profile.getImage());
	            dto.setImageUrl(base64Image);
	        }

	        userData.put("profile", dto);
	    }

	    return ResponseEntity.ok(userData);
	}
	
	
	@GetMapping("/users/unassigned")
	public ResponseEntity<?> getUsersWithoutRoleUser() {
	    Optional<Role> roleUserOpt = roleRepository.findByRoleName("ROLE_USER");

	    if (roleUserOpt.isEmpty()) {
	        return ResponseEntity.badRequest().body("ROLE_USER not found");
	    }

	    Role roleUser = roleUserOpt.get();
	    List<User> users = userRepository.findUsersWithoutRole(roleUser);

	    // Build a list of user details with roles
	    List<Map<String, Object>> result = users.stream().map(u -> {
	        Map<String, Object> map = new HashMap<>();
	        map.put("id", u.getId());
	        map.put("username", u.getUsername());
	        map.put("roles", u.getRoles().stream()
	                .map(Role::getRoleName)
	                .collect(Collectors.toList())); // include roles here
	        return map;
	    }).collect(Collectors.toList());

	    return ResponseEntity.ok(result);
	}


	@GetMapping("/current")
	public ResponseEntity<User> getCurrentUser(Authentication authentication) {
		// Get username from authentication
		String username = authentication.getName();

		// Fetch user details from service
		User user = userService.getUserByUsername(username);

		return ResponseEntity.ok(user);
	}

	@GetMapping("/users")
	@ResponseStatus(HttpStatus.OK)
	@PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
	public List<User> getAllUsers() {
		return userService.getAllUsers();
	}

	@GetMapping("/user")
	@ResponseStatus(HttpStatus.OK)
	public User getUserByUsername(@RequestParam String username) {
		return userService.getUserByUsername(username);
	}

	@PostMapping("/register")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<String> registerUser(@Valid @RequestBody UserRequest userRequest) {
		if (userRepository.existsByUsername(userRequest.getUsername())) 
	        return ResponseEntity
	                .badRequest()
	                .body("Error: Username is already taken!");
		
		if (userRequest.getPassword() == null || userRequest.getPassword().isBlank()) {
			return ResponseEntity.badRequest().body("Password cannot be null or empty.");
		}

		userService.registerUser(userRequest);
		return ResponseEntity.ok("User registered successfully. ");
	}
}

