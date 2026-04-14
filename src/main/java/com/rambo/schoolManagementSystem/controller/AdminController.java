package com.rambo.schoolManagementSystem.controller;

import com.rambo.schoolManagementSystem.model.*;
import com.rambo.schoolManagementSystem.model.Package;
import com.rambo.schoolManagementSystem.service.AdminService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
public class AdminController {
    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }
    @PostMapping("/add_package")
    public ResponseEntity<Response> addPackage(@ModelAttribute Package request) {
        return ResponseEntity.ok(adminService.addPackage(request));
    }
    @PostMapping("/add_school")
    public ResponseEntity<Response> addSchool(@ModelAttribute AddSchool request) {
        return ResponseEntity.ok(adminService.addSchool(request));
    }
    @PostMapping("/delete_school")
    public ResponseEntity<Response> deleteSchool(@RequestBody School id){
        return ResponseEntity.ok(adminService.deleteSchool(id));
    }
    @PostMapping("/update_school")
    public ResponseEntity<Response> updateSchool(@RequestBody School request){
        return ResponseEntity.ok(adminService.updateSchool(request));
    }
    @PostMapping("/delete_package")
    public ResponseEntity<Response> deletePackage(@RequestBody Package id){
        return ResponseEntity.ok(adminService.deletePackage(id));
    }
    @PostMapping("/update_package")
    public ResponseEntity<Response> updatePackage(@ModelAttribute Package request){
        return ResponseEntity.ok(adminService.updatePackage(request));
    }


}
