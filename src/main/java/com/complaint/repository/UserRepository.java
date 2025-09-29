package com.complaint.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.complaint.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {
	Optional<User> findByEmail(String email);
}
