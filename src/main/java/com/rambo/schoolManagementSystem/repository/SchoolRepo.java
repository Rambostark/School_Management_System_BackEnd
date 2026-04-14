package com.rambo.schoolManagementSystem.repository;

import com.rambo.schoolManagementSystem.model.School;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SchoolRepo extends JpaRepository<School,Integer> {
    Optional<School>findByUserId(int user);
}
