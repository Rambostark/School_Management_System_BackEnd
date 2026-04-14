package com.rambo.schoolManagementSystem.controller;


import com.rambo.schoolManagementSystem.model.RegisterResponse;
import com.rambo.schoolManagementSystem.model.User;
import com.rambo.schoolManagementSystem.service.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }
//
//    @PostMapping("/register")
//    public ResponseEntity<RegisterResponse> register(@ModelAttribute User request) {
//        return ResponseEntity.ok(authenticationService.register(request));
//    }

    @PostMapping("/login")
    public ResponseEntity<RegisterResponse> login(@ModelAttribute User request) throws InterruptedException {
        return ResponseEntity.ok(authenticationService.authenticate(request));
    }

    @GetMapping("/admin_only")
    public ResponseEntity<String> check() {
        return ResponseEntity.ok("This is admin");
    }

    @GetMapping("/")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Hai This is Rambo");
    }
}
