package com.complaint.dto;

import java.time.LocalDateTime;

import com.complaint.entity.Status;
import com.complaint.entity.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ComplaintDto {
	private Long id;

	private String title;

	private String description;

	private String category;

	private Status status = Status.PENDING;

	private User submittedBy;

	private User assignedTo;

	private String attachments;

	private String location;

	private String feedback;

	private LocalDateTime createdAt = LocalDateTime.now();

	private LocalDateTime updatedAt = LocalDateTime.now();

}
