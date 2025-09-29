package com.complaint.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.complaint.dto.ComplaintDto;
import com.complaint.repository.ComplaintRepository;
import com.complaint.service.ComplaintService;

@Service
public class ComplaintServiceImpl implements ComplaintService {
	@Autowired
	private ComplaintRepository complaintRepository;
	@Override
	public ComplaintDto saveComplaint(ComplaintDto complaintDto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ComplaintDto updateComplaint(Long id, ComplaintDto complaintDto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ComplaintDto getComplaintById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<ComplaintDto> allComplaint() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteComplaint(Long id) {
		// TODO Auto-generated method stub

	}

}
