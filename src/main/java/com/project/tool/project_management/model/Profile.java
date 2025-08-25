package com.project.tool.project_management.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Data;

@Data
@Entity
public class Profile {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String designation;
	private int experience;
	private String domain;
	private String gender;
	private String level;
	@ElementCollection
    private List<String> skills;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] image;
}
