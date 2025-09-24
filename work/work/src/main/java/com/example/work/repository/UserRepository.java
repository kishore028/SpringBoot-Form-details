package com.example.work.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.work.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	

}
