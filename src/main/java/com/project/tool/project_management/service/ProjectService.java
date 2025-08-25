package com.project.tool.project_management.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.project.tool.project_management.model.Project;
import com.project.tool.project_management.model.User;
import com.project.tool.project_management.repository.ProjectRepository;
import com.project.tool.project_management.repository.UserRepository;

@Service
public class ProjectService {

	private final ProjectRepository projectRepo;
	private final UserRepository userRepo;

	public ProjectService(ProjectRepository projectRepo, UserRepository userRepo) {
		this.projectRepo = projectRepo;
		this.userRepo = userRepo;
	}

	public Project save(Project project) {

		return projectRepo.save(project);
	}

	public List<Project> getAll() {

		return projectRepo.findAll();
	}

	public List<Project> getPendingProjects() {

		return projectRepo.findByIsCompletedFalse();
	}
	
	public void assignTeamToProject(Long projectId, List<Long> userIds, Long leadId) {
        Project project = projectRepo.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found"));

        User user = userRepo.findById(leadId).orElseThrow(() -> new UsernameNotFoundException("User not found"));
        List<User> users = userRepo.findAllById(userIds);
        project.setUsers(new ArrayList<User>(users)); // Assuming Project has `@ManyToMany List<User> users`
        project.setTeamLead(user.getUsername());
        projectRepo.save(project);
    }

	public Project getProjectWithTeam(Long projectId) {
	    return projectRepo.findById(projectId)
	            .orElseThrow(() -> new RuntimeException("Project not found"));
	}
	
	public List<Project> getUnassignedProjects(){
		return projectRepo.findByTeamLeadIsNull();
	}

	public List<Project> getAssignedProjects() {

		return projectRepo.findByTeamLeadNotNull();
	}

}
