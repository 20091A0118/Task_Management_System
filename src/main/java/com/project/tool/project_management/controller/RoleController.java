package com.project.tool.project_management.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.tool.project_management.model.Role;
import com.project.tool.project_management.service.RoleService;
import com.project.tool.project_management.service.UserService;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

	private final RoleService roleService;
    private final UserService userService;

    public RoleController(RoleService roleService, UserService userService) {
        this.roleService = roleService;
        this.userService = userService;
    }

    @PostMapping("/add") 
    @PreAuthorize("hasAnyRole('TEAMLEAD', 'ADMIN')")

    public ResponseEntity<Role> addRole(@RequestBody Role role) {
    	System.out.println("called this method");
        return ResponseEntity.ok(roleService.saveRole(role));
    }

    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('TEAMLEAD', 'ADMIN')")

    public ResponseEntity<List<Role>> getAllRoles() {
        return ResponseEntity.ok(roleService.getAllRoles());
    }

    @PostMapping("/assign")
    @PreAuthorize("hasAnyRole('TEAMLEAD', 'ADMIN')")

    public ResponseEntity<String> assignRoleToUser(@RequestParam String username, @RequestParam String role) {
        userService.assignRoleToUser(username, role);
        return ResponseEntity.ok("Role assigned successfully!");
    }
}
