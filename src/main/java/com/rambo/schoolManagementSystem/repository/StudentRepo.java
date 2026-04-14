package com.rambo.schoolManagementSystem.repository;

import com.rambo.schoolManagementSystem.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Integer> {
}
