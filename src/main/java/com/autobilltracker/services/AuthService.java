package com.autobilltracker.services;

import com.autobilltracker.records.JwtRequest;
import com.autobilltracker.records.JwtResponse;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;


import jakarta.servlet.http.HttpServletRequest;

@Lazy
@Service
public interface AuthService {
//    public AuthResponse register(UserRecord request);
    public JwtResponse login(JwtRequest request);
//    public void logout(HttpServletRequest request);
}
