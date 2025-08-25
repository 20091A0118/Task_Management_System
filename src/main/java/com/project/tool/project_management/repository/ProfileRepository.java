package com.project.tool.project_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.tool.project_management.model.Profile;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

}
