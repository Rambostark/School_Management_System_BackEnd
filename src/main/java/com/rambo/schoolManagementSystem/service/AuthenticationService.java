package com.rambo.schoolManagementSystem.service;

import com.rambo.schoolManagementSystem.model.RegisterResponse;
import com.rambo.schoolManagementSystem.model.Role;
import com.rambo.schoolManagementSystem.model.Token;
import com.rambo.schoolManagementSystem.model.User;
import com.rambo.schoolManagementSystem.repository.TokenRepo;
import com.rambo.schoolManagementSystem.repository.UserRepo;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthenticationService {
    private final UserRepo userRepository;
    private final TokenRepo tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(UserRepo userRepository, TokenRepo tokenRepository, PasswordEncoder passwordEncoder, JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }
    public RegisterResponse register(User request){
        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            return new RegisterResponse("User already Exists","Failed");
        }
        User user=new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.valueOf("EMPLOYEE"));
        String token=jwtService.generateToken(user);
        userRepository.save(user);
        return new RegisterResponse("Registration Successful","Success");
    }
    public RegisterResponse authenticate(User request) throws InterruptedException {

            try{
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getEmail(),
                                request.getPassword()
                        )
                );
            }catch (BadCredentialsException e){
                Thread.sleep(3000);

                return new RegisterResponse("Invalid Login Credentials","false");
            }


            User user = userRepository.findByEmail(request.getEmail()).orElseThrow();
        if(user.isActive()){

            String jwt = jwtService.generateToken(user);

            revokeAllTokenByUser(user);
            saveUserToken(jwt, user);

            return new RegisterResponse(jwt,"Login Successful",user.getRole().toString().toLowerCase());
        }else{
            return new RegisterResponse("Your Account is InActive","false");

        }


    }
    private void revokeAllTokenByUser(User user) {
        List<Token> validTokens = tokenRepository.findAllTokensByUser(user.getId());
        if(validTokens.isEmpty()) {
            return;
        }


        validTokens.forEach(t-> t.setLoggedOut(true));

        tokenRepository.saveAll(validTokens);
    }
    private void saveUserToken(String jwt, User user) {
        Token token = new Token();
        token.setToken(jwt);
        token.setLoggedOut(false);
        token.setUser(user);
        tokenRepository.save(token);
    }
}
