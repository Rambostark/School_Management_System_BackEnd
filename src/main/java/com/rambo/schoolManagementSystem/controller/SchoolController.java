package com.rambo.schoolManagementSystem.controller;

import com.rambo.schoolManagementSystem.model.*;
import com.rambo.schoolManagementSystem.service.SchoolService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class SchoolController {
    private final SchoolService schoolService;

    public SchoolController(SchoolService schoolService) {
        this.schoolService = schoolService;
    }

    @PostMapping("/add_student")
    public ResponseEntity<Response> addStudent(@RequestHeader(HttpHeaders.AUTHORIZATION) String token, @ModelAttribute AddStudent request) {
        return ResponseEntity.ok(schoolService.addStudent(request, token.substring(7)));
    }@PostMapping("/add_teacher")
    public ResponseEntity<Response> addTeacher(@RequestHeader(HttpHeaders.AUTHORIZATION) String token, @ModelAttribute AddTeacher request) {
        return ResponseEntity.ok(schoolService.addTeacher(request, token.substring(7)));
    }

    @GetMapping("/school_profile")
    public ResponseEntity<SchoolProfile> schoolProfile(@RequestHeader(HttpHeaders.AUTHORIZATION) String token) {
        return ResponseEntity.ok(schoolService.schoolProfile(token.substring(7)));
    }

    @GetMapping("/package_list")
    public ResponseEntity<List<PackageList>> packageList() {
        return ResponseEntity.ok(schoolService.packageList());
    }

//    @PostMapping("/add_parent")
//    public ResponseEntity<Response> addParent(@ModelAttribute Parent request){
//        return ResponseEntity.ok(adminService.addParent(request));
//    }

    @PostMapping("/send")
    public String sendNotification(@RequestBody Map<String,String>payload){
        String token= payload.get("token");
        String title= payload.get("title");
        String body= payload.get("body");
       return schoolService.sendNotification(token,title,body);

    }
}
