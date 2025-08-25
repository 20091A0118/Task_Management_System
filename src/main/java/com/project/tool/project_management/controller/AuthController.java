package com.project.tool.project_management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.tool.project_management.dto.JwtRequest;
import com.project.tool.project_management.dto.JwtResponse;
import com.project.tool.project_management.service.AuthService;
import com.project.tool.project_management.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	@Autowired
	private AuthService authService;
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/login")
	public ResponseEntity<JwtResponse> login(@RequestBody JwtRequest jwtRequest) {
		
		System.out.println("here ==> d");
		return new ResponseEntity<>(authService.login(jwtRequest),HttpStatus.OK);
				
	}
	
	 @PostMapping("/assign-role/{userId}/{roleId}")
	    public ResponseEntity<String> assignRole(
	            @PathVariable Long userId, 
	            @PathVariable Long roleId) {
	        userService.assignRoleToUser(userId, roleId);
	        return ResponseEntity.ok("Role assigned successfully");
	    }

}
