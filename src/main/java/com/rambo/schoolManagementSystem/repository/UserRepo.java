package com.rambo.schoolManagementSystem.repository;

import com.rambo.schoolManagementSystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Integer> {
    Optional<User> findByEmail(String name);
    Optional<User> findByName(String name);
}
