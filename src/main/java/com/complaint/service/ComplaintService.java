package com.complaint.service;

import java.util.List;

import com.complaint.dto.ComplaintDto;

public interface ComplaintService {
	ComplaintDto saveComplaint(ComplaintDto complaintDto);
	ComplaintDto updateComplaint(Long id, ComplaintDto complaintDto);
	ComplaintDto getComplaintById(Long id);
	List<ComplaintDto> allComplaint();
	void deleteComplaint(Long id);
}
