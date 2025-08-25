package com.project.tool.project_management.jwt;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	private final JwtAuthHelper jwtHelper;

    public JwtAuthenticationFilter(JwtAuthHelper jwtHelper) {
        this.jwtHelper = jwtHelper;
    }
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, 
                                    HttpServletResponse response, 
                                    FilterChain filterChain) 
                                    throws ServletException, IOException {
        
        String authHeader = request.getHeader("Authorization");
        
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            
            if (jwtHelper.validateToken(token)) {
                String username = jwtHelper.getUsernameFromToken(token);
                List<GrantedAuthority> authorities = jwtHelper.getRolesFromToken(token).stream()
        		        .map(SimpleGrantedAuthority::new)
        		        .collect(Collectors.toList());
        		    System.out.println("=================> "+authorities);
        		    UsernamePasswordAuthenticationToken authToken = 
        		        new UsernamePasswordAuthenticationToken(
        		            username,
        		            null,
        		            authorities // Include actual authorities
        		        );
        		    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        filterChain.doFilter(request, response);
    }
}
