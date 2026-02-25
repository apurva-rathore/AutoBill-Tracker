package com.autobilltracker.security.filter;

import com.autobilltracker.security.jwt.JwtService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;


@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        //Step 1:Retrive the value of the "Authorization" from the incoming request
        String authHeader = request.getHeader("Authorization");

        //Step 2: Check if Authorization header is present and starts with "Bearer"
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            logger.warn("No Bearer token found in request: "+request.getRequestURI());
            filterChain.doFilter(request,response);
            return;
        }
        //Step 3: Remove "Bearer " prefix to get actual jwt token
        String token = authHeader.substring(7);
        try{
            //Step 4: validate jwt with signing key for signature validity, token exp, structure
            if (jwtService.isTokenValid(token)) {
                //Step 5: extract all claims from the jwt
                Claims claims = jwtService.parseClaims(token);
                String email = claims.getSubject();
                String role = claims.get("role", String.class);
                //Step 6: convert role into Spring Security authority
                List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_" + role));
                //Step 7: Create Authentication obj that represents successfully authenticated user
                //- Principal -> email
                //-Cred -> null (password not needed after authentication
                //- Authorities -> user's roles/permissions
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(email, null, authorities);
                //Step 10: Store the Authentication object in the SecurityContext
                SecurityContextHolder.getContext().setAuthentication(authentication);
            } else {
                logger.error("Invalid JWT Token for request {}"+ request.getRequestURI());
                sendErrorResponse(response, "Invalid or Expired Token", HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
            }catch (Exception exception){
            logger.error("Authentication error: {}"+ exception.getMessage());
            sendErrorResponse(response,"Token processing error:",HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        // Step 11: continue the filter chain to reach controller
        filterChain.doFilter(request, response);
    }

    private void sendErrorResponse(HttpServletResponse response, String message, int status) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json");
        response.getWriter().write("{\"error\": \"" + message + "\"}");
    }
}

