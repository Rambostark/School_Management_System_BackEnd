package com.rambo.schoolManagementSystem.config;


import com.rambo.schoolManagementSystem.model.Role;
import com.rambo.schoolManagementSystem.model.User;
import com.rambo.schoolManagementSystem.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInitialize implements ApplicationRunner {
    @Value("${admin.name}")
    String  name;
    @Value("${admin.email}")
    String email;
    @Value("${admin.password}")
    String password;
    @Value("${admin.role}")
    String role;
    @Autowired
    private final UserRepo userRepository;
    @Autowired
    private final PasswordEncoder passwordEncoder;

    public AdminInitialize(UserRepo userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        if(userRepository.findByEmail(email).isEmpty()){
            User user=new User();
            user.setRole(Role.valueOf(role));
            user.setName(name);
            user.setEmail(email);
            user.setPassword(passwordEncoder.encode(password));
            user.setActive(true);
            userRepository.save(user);
        }

    }
}
