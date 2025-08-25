package com.project.tool.project_management.controller;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.project.tool.project_management.dto.ProfileDTO;
import com.project.tool.project_management.model.Profile;
import com.project.tool.project_management.model.User;
import com.project.tool.project_management.repository.ProfileRepository;
import com.project.tool.project_management.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

	private final UserService userService;
    private final ProfileRepository profileRepository;

    public ProfileController(UserService userService, ProfileRepository profileRepository) {
        this.userService = userService;
        this.profileRepository = profileRepository;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('USER', 'MANAGER','TEAMLEAD')")
    public ResponseEntity<String> registerProfile(
            @RequestPart("data") @Valid ProfileDTO profileDTO,
            @RequestPart(value = "file", required = false) MultipartFile file) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        User user = userService.getUserByUsername(username);

        try {
            Profile profile = new Profile();
            profile.setDesignation(profileDTO.getDesignation());
            profile.setExperience(profileDTO.getExperience());
            profile.setDomain(profileDTO.getDomain());
            profile.setGender(profileDTO.getGender());
            profile.setLevel(profileDTO.getLevel());
            profile.setSkills(profileDTO.getSkills());

            if (file != null && !file.isEmpty()) {
                profile.setImage(file.getBytes());
            }

            // Save profile and set to user
            Profile savedProfile = profileRepository.save(profile);
            user.setProfile(savedProfile);
            userService.updateUser(user);

            return ResponseEntity.ok("Profile registered successfully.");
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to save profile image.");
        }
    }
}
