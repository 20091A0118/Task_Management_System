package com.project.tool.project_management.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfileDTO {

	private String designation;
    private int experience;
    private String domain;
    private String gender;
    private String level;
    private List<String> skills;
    private String imageUrl; 
}
