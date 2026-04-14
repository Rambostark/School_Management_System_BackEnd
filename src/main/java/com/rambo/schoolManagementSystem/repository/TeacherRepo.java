package com.rambo.schoolManagementSystem.repository;

import com.rambo.schoolManagementSystem.model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepo extends JpaRepository<Teacher,Integer> {

}
