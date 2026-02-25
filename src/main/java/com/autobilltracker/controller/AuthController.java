package com.autobilltracker.controller;

import com.autobilltracker.records.JwtRequest;
import com.autobilltracker.records.JwtResponse;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.autobilltracker.services.AuthService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(@Lazy AuthService authService) {
        this.authService = authService;
    }

    /***********************************************************************************************/
    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody JwtRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
//    /***********************************************************************************************/
//   @PostMapping("/logout")
//    public ResponseEntity<String> logout(HttpServletRequest request) {
//        authService.logout(request);
//        return ResponseEntity.ok("Logged out successfully");
//    }


}
