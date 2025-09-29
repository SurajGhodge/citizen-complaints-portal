package com.complaint.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.complaint.entity.Complaints;

public interface ComplaintRepository extends JpaRepository<Complaints, Long> {

}
