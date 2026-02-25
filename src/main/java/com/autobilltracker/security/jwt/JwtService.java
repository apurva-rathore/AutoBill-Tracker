package com.autobilltracker.security.jwt;

import io.jsonwebtoken.Claims;

public interface JwtService {
    public String generateJwt(Long userId,String email, String timezone, String role);
    public Claims parseClaims(String token);
    public Boolean isTokenValid(String token);
}
