package com.project.tool.project_management.dto;

import java.util.List;
import java.util.stream.Collectors;

import com.project.tool.project_management.model.User;

import lombok.Data;
import lombok.Builder;

@Data
public class ProjectDTO {

	private long id;
    private String projectName;
    private int teamSize;
    private String projectDomain;
    private String teamLead;
    private int duration;
    private boolean isCompleted;
    private boolean isConfirmed;
    private List<UserDTO> users;

    // Put @Builder on THIS constructor so the builder matches these params.
    @Builder(builderClassName = "ProjectDTOBuilder")
    public ProjectDTO(long id,
    				  String projectName,
                      int teamSize,
                      String projectDomain,
                      String teamLead,
                      int duration,
                      boolean isCompleted,
                      boolean isConfirmed,
                      List<User> users) {
    	this.id = id;
        this.projectName   = projectName;
        this.teamSize      = teamSize;
        this.projectDomain = projectDomain;
        this.teamLead      = teamLead;
        this.duration      = duration;
        this.isCompleted   = isCompleted;
        this.isConfirmed   = isConfirmed;

        // Convert List<User> -> List<UserDTO>
        this.users = users == null ? null :
                users.stream()
                     .map(u -> new UserDTO(u.getId(),u.getProfile(), u.getUsername()))
                     .collect(Collectors.toList());
    }
}
