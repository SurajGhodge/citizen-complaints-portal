package com.complaint.entity;


import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Complaints {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String title;

	@Column(columnDefinition = "TEXT")
	private String description;

	private String category;

	@Enumerated(EnumType.STRING)
	private Status status = Status.PENDING;
	@ManyToOne
	@JoinColumn(name = "submitted_by")
	private User submittedBy;

	@ManyToOne
	@JoinColumn(name = "assigned_to")
	private User assignedTo;

	private String attachments; // comma-separated URLs or JSON array

	private String location;

	private String feedback;

	private LocalDateTime createdAt = LocalDateTime.now();

	private LocalDateTime updatedAt = LocalDateTime.now();

	// Getters and Setters
}
