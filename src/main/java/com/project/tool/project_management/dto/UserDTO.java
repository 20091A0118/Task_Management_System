package com.project.tool.project_management.dto;

import java.util.Base64;

import com.project.tool.project_management.model.Profile;

import lombok.Data;

@Data
public class UserDTO {

	private long id;
	private String username;
	private ProfileDTO profile;
	public UserDTO() {

	}
	public UserDTO(long id,Profile profile, String username) {
		this.id = id;
		this.username = username;
		this.profile = ProfileDTO.builder()
					.designation(profile.getDesignation())
					.domain(profile.getDomain())
					.experience(profile.getExperience())
					.gender(profile.getGender())
					.level(profile.getLevel())
					.imageUrl(this.convertToStringImg(profile))
					.skills(profile.getSkills())
					.build();
	}
	
	private String convertToStringImg(Profile profile) {

		if (profile.getImage() != null) {
            String base64Image = "data:image/jpeg;base64," +
                    Base64.getEncoder().encodeToString(profile.getImage());
            return base64Image;
        }
		return null;
	}
}
