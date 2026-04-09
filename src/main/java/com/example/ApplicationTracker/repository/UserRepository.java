package com.example.ApplicationTracker.repository;

import com.example.ApplicationTracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}