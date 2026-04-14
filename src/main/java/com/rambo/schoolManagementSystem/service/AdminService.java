package com.rambo.schoolManagementSystem.service;

import com.rambo.schoolManagementSystem.model.*;
import com.rambo.schoolManagementSystem.model.Package;
import com.rambo.schoolManagementSystem.repository.PackageRepo;
import com.rambo.schoolManagementSystem.repository.SchoolRepo;
import com.rambo.schoolManagementSystem.repository.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AdminService {
    private  final PackageRepo packageRepo;
    private final UserRepo userRepo;
    private final SchoolRepo schoolRepo;
    private final PasswordEncoder passwordEncoder;


    public AdminService(PackageRepo packageRepo, UserRepo userRepo, SchoolRepo schoolRepo, PasswordEncoder passwordEncoder) {
        this.packageRepo = packageRepo;
        this.userRepo = userRepo;
        this.schoolRepo = schoolRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public Response addPackage(Package request) {
        request.setActive(true);
        packageRepo.save(request);
        return  new Response("Package Added","Success");
    }

    public Response addSchool(AddSchool request) {
        if(userRepo.findByEmail(request.getEmail()).isPresent()){
            return new Response("User already Exists","Failed");
        }
        User user=new User();
        user.setName(request.getSchoolName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.valueOf("SCHOOL"));
        user.setActive(true);
        userRepo.save(user);
        Package packages=packageRepo.findById(request.getPackageId()).orElseThrow();
        School school=new School();
        school.setSchoolName(request.getSchoolName());
        school.setSchoolType(request.getSchoolType());
        school.setUser(user);
        school.setaPackage(packages);
        school.setActive(true);
        schoolRepo.save(school);
        return  new Response("School Added","Success");
    }

    public Response deleteSchool(School id) {
        School school=schoolRepo.findById(id.getId()).orElseThrow();
        school.setActive(false);
        schoolRepo.save(school);
        User user=userRepo.findById(school.getUser().getId()).orElseThrow();
        user.setActive(false);
        userRepo.save(user);
        return  new Response("School Deleted","Success");
    }

    public Response updateSchool(School request) {
        School school=schoolRepo.findById(request.getId()).orElseThrow();
        school.setSchoolName(request.getSchoolName());
        school.setSchoolType(request.getSchoolType());
//        Package aPackage=packageRepo.findById(request.getaPackage());
//        school.setaPackage(request.getaPackage());
        schoolRepo.save(school);
        return  new Response("School Updated","Success");

    }

    public Response deletePackage(Package id) {
        Package aPackage=packageRepo.findById(id.getId()).orElseThrow();
        aPackage.setActive(false);
        packageRepo.save(aPackage);
        return  new Response("Package Deleted","Success");

    }

    public Response updatePackage(Package request) {
        Package aPackage=packageRepo.findById(request.getId()).orElseThrow();
        aPackage.setPackageName(request.getPackageName());
        aPackage.setAmount(request.getAmount());
        aPackage.setStudent(request.getStudent());
        aPackage.setTeacher(request.getTeacher());
        aPackage.setAmount(request.getAmount());
        aPackage.setValidity(request.getValidity());
        packageRepo.save(aPackage);
        return  new Response("Package Updated","Success");

    }


}
