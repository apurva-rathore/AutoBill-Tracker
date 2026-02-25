package com.autobilltracker.services.serviceImpl;

import com.autobilltracker.entities.User;
import com.autobilltracker.exceptions.custom.PasswordMismatchException;
import com.autobilltracker.exceptions.custom.ResouceNotFoundException;
import com.autobilltracker.records.JwtRequest;
import com.autobilltracker.records.JwtResponse;
import com.autobilltracker.repository.UserRepository;
import com.autobilltracker.security.jwt.JwtService;
import com.autobilltracker.services.AuthService;

import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Lazy
@Service
public class AuthServiceImpl implements AuthService {

    public final UserRepository userRepository;
    public final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(@Lazy UserRepository userRepository,
                           JwtService jwtService,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public JwtResponse login(JwtRequest request) {
        User user= userRepository.findByEmail(request.email()).orElseThrow(
                ()->new ResouceNotFoundException("No user exist with this email:"+request.email()));
        if(!passwordEncoder.matches(request.password(),user.getPassword())){
            throw new PasswordMismatchException("Incorrect credentials! Please try again...");
        }
        return new JwtResponse(jwtService.generateJwt(user.getUserId(), user.getEmail(),user.getTimezone(), user.getRole()));
    }
}
