package com.rambo.schoolManagementSystem.service;

import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.FirebaseMessagingException;
import com.google.firebase.messaging.Message;
import com.google.firebase.messaging.Notification;
import com.rambo.schoolManagementSystem.model.*;
import com.rambo.schoolManagementSystem.model.Package;
import com.rambo.schoolManagementSystem.repository.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SchoolService {
    private final JwtService jwtService;
    private final SchoolRepo schoolRepo;
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final StudentRepo studentRepo;
    private final PackageRepo packageRepo;
    private final TeacherRepo teacherRepo;
    private final FirebaseMessaging firebaseMessaging;

    public SchoolService(JwtService jwtService, SchoolRepo schoolRepo, UserRepo userRepo, PasswordEncoder passwordEncoder, StudentRepo studentRepo, PackageRepo packageRepo, TeacherRepo teacherRepo, FirebaseMessaging firebaseMessaging) {
        this.jwtService = jwtService;
        this.schoolRepo = schoolRepo;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.studentRepo = studentRepo;
        this.packageRepo = packageRepo;
        this.teacherRepo = teacherRepo;
        this.firebaseMessaging = firebaseMessaging;
    }

    public Response addStudent(AddStudent request, String token) {
        if (userRepo.findByEmail(request.getGmail()).isPresent()) {
            return new Response("User already Exists", "Failed");
        }
        User schoolId = userRepo.findByEmail(jwtService.extractUsername(token)).orElseThrow();
        School school = schoolRepo.findByUserId(schoolId.getId()).orElseThrow();
        User user = new User();
        user.setName(request.getFirstName());
        user.setEmail(request.getGmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.valueOf("STUDENT"));
        user.setActive(true);
        userRepo.save(user);
        Student student = new Student();
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setAddress(request.getAddress());
        student.setDateOfBirth(request.getDateOfBirth());
        student.setEnrollmentDate(request.getEnrollmentDate());
        student.setStd(request.getStd());
        student.setSection(request.getSection());
        student.setUser(user);
        student.setSchool(school);
        studentRepo.save(student);
        return new Response("Student Added", "Success");

    }

    public SchoolProfile schoolProfile(String token) {
        User schoolId = userRepo.findByEmail(jwtService.extractUsername(token)).orElseThrow();
        School school = schoolRepo.findByUserId(schoolId.getId()).orElseThrow();
        SchoolProfile schoolProfile = new SchoolProfile();
        schoolProfile.setSchoolName(school.getSchoolName());
        schoolProfile.setSchoolType(school.getSchoolType());
        return schoolProfile;
    }

    public List<PackageList> packageList() {
        List<Package> packages = packageRepo.findAll();
        List<PackageList> packageLists = new ArrayList<>();
        for (Package aPackage : packages) {
            PackageList packageList = new PackageList();
            packageList.setPackageName(aPackage.getPackageName());
            packageList.setStudent(aPackage.getStudent());
            packageList.setAmount(aPackage.getAmount());
            packageList.setValidity(aPackage.getValidity());
            packageList.setTeacher(aPackage.getTeacher());
            packageList.setControlPanel(aPackage.getControlPanel());
            packageLists.add(packageList);
        }
        return packageLists;
    }

    public Response addTeacher(AddTeacher request, String token) {
        if (userRepo.findByEmail(request.getEmail()).isPresent()) {
            return new Response("User already Exists", "Failed");
        }
        User schoolId = userRepo.findByEmail(jwtService.extractUsername(token)).orElseThrow();
        School school = schoolRepo.findByUserId(schoolId.getId()).orElseThrow();
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.valueOf("TEACHER"));
        user.setActive(true);
        userRepo.save(user);
        Teacher teacher = new Teacher();
        teacher.setTeacherId("");
        teacher.setSchool(school);
        teacher.setEmail(request.getEmail());
        teacher.setPhone(request.getPhone());
        teacher.setUser(user);
        teacher.setName(request.getName());
        teacherRepo.save(teacher);
        return new Response("Teacher Added", "Success");

    }

    public String sendNotification(String token, String title, String body) {
        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();
        Message message = Message.builder().
                setToken(token)
                .setNotification(notification)
                .build();
        try {
            firebaseMessaging.send(message);
            return "Notification Send";
        } catch (FirebaseMessagingException e) {
            e.printStackTrace();
            return "Failed";
        }
    }
}
