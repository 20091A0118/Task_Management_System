package com.project.tool.project_management.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import com.project.tool.project_management.dto.SprintRequestDTO;
import com.project.tool.project_management.dto.TaskRequestDto;
import com.project.tool.project_management.model.Project;
import com.project.tool.project_management.model.Sprint;
import com.project.tool.project_management.model.Task;
import com.project.tool.project_management.model.User;
import com.project.tool.project_management.repository.ProjectRepository;
import com.project.tool.project_management.repository.SprintRepository;
import com.project.tool.project_management.repository.TaskRepository;
import com.project.tool.project_management.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SprintService {

	private final SprintRepository sprintRepository;
	private final ProjectRepository projectRepository;
	private final UserRepository userRepository;
	private final TaskRepository taskRepository;

	public Sprint createSprint(SprintRequestDTO dto) {
		Project project = projectRepository.findById(dto.getProjectId())
				.orElseThrow(() -> new RuntimeException("Project not found"));

		Sprint sprint = new Sprint();
		sprint.setSprintNumber(dto.getSprintNumber());
		sprint.setSprintName(dto.getSprintName());
		sprint.setTeamLead(dto.getTeamLead());
		sprint.setProjectName(dto.getProjectName());
		sprint.setProject(project);

		List<Task> tasks = new ArrayList<>();

		for (TaskRequestDto t : dto.getTasks()) {
			User assignedUser = userRepository.findByUsername(t.getAssignedTo())
					.orElseThrow(() -> new RuntimeException("User not found: " + t.getAssignedTo()));

			Task task = new Task();
			task.setTaskName(t.getTaskName());
			task.setDuration(t.getDuration());
			task.setAssignedTo(assignedUser.getUsername());
			task.setCompleted(false);
			task.setConfirmed(false);
			task.setCreatedBy(assignedUser);
			task.setSprint(sprint); // ✅ correct bidirectional link

			tasks.add(task);
		}

		sprint.setTasks(tasks);

		return sprintRepository.save(sprint); // ✅ cascade saves tasks
	}

	public List<SprintRequestDTO> getSprintsByProjectId(Long projectId) {
		List<Sprint> all = sprintRepository.findByProjectId(projectId);
		System.out.println(all);
		List<SprintRequestDTO> sprints = all.stream()
				.map(s ->  new SprintRequestDTO(
					projectId,
					s.getSprintNumber(),
					s.getSprintName(),
					s.getTeamLead(),
					s.getProjectName(),
					s.getTasks(),  // setting task,project entities
					s.getProject() // the both object data mapped to DTO in Dto Constructor
				)).collect(Collectors.toList());
		
		System.out.println("from sprint service");
		
		System.out.println(all.get(1).getProject().getUsers());
		return sprints;
	}

	public Optional<Sprint> getSprintById(Long id) {
		Optional<Sprint> opt = sprintRepository.findById(id);
		System.out.println("from service====");
		System.out.println(opt.get());
		return opt;
	}

	public void deleteSprint(Long id) {
		sprintRepository.deleteById(id);
	}

	@Transactional
	public Sprint updateSprint(Long sprintId, SprintRequestDTO dto) {
		Sprint sprint = sprintRepository.findById(sprintId).orElseThrow(() -> new RuntimeException("Sprint not found"));

		// Update sprint-level fields
		sprint.setSprintName(dto.getSprintName());
		sprint.setSprintNumber(dto.getSprintNumber());
		sprint.setTeamLead(dto.getTeamLead());
		sprint.setProjectName(dto.getProjectName());

		// Optional: update project if changed
		if (dto.getProjectId() != null && !dto.getProjectId().equals(sprint.getProject().getId())) {
			Project project = projectRepository.findById(dto.getProjectId())
					.orElseThrow(() -> new RuntimeException("Project not found"));
			sprint.setProject(project);
		}

		// Clear old tasks
		taskRepository.deleteAll(sprint.getTasks());

		// Recreate updated tasks
		List<Task> updatedTasks = new ArrayList<>();

		for (TaskRequestDto taskDto : dto.getTasks()) {
			User user = userRepository.findByUsername(taskDto.getAssignedTo())
					.orElseThrow(() -> new RuntimeException("User not found: " + taskDto.getAssignedTo()));

			Task task = new Task();
			task.setTaskName(taskDto.getTaskName());
			task.setDuration(taskDto.getDuration());
			task.setAssignedTo(user.getUsername());
			task.setCompleted(taskDto.isCompleted());
			task.setConfirmed(taskDto.isConfirmed());
			task.setCreatedBy(user); // Optional
			task.setSprint(sprint);

			updatedTasks.add(task);
		}

		sprint.setTasks(updatedTasks);
		return sprintRepository.save(sprint); // Saves both sprint & updated tasks
	}
}
