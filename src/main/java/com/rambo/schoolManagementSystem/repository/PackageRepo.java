package com.rambo.schoolManagementSystem.repository;

import com.rambo.schoolManagementSystem.model.Package;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PackageRepo extends JpaRepository<Package,Integer> {

}
