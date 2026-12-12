package com.paytrail.backend.config;

import com.paytrail.backend.user.JwtService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws ServletException, IOException {
        // read auth header
        String authHeader = req.getHeader("Authorization");

        if(authHeader==null || !authHeader.startsWith("Bearer ")){
            chain.doFilter(req, res);
            return;
        }
        String token = authHeader.substring(7).trim();
        Long userId = null;
       try {
           userId = jwtService.parseUserId(token);
       } catch(JwtException | IllegalArgumentException e) {
           chain.doFilter(req, res);
           return;
       }
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userId, null, List.of());
        SecurityContextHolder.getContext().setAuthentication(authToken);
        chain.doFilter(req, res);
    }
}
