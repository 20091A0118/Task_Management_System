package com.project.tool.project_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.project.tool.project_management.model.Role;
import com.project.tool.project_management.repository.RoleRepository;

@Service
public class RoleService {

	private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Role saveRole(Role role) {
        return roleRepository.save(role);
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
}
