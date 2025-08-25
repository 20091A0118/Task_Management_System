package com.project.tool.project_management.security;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.project.tool.project_management.model.User;
import com.project.tool.project_management.repository.UserRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;

@Component
public class CustomUserDetailsService implements UserDetailsService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    HttpSession session;
    
    @Autowired
    HttpServletRequest request;

//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//        try {
//            User user = userRepository.findByUsername(username)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//
//            session.setAttribute("isAdmin", user.isAdmin());
//            
//            System.out.println("=========> password: "+user.getPassword());
//            System.out.println("=======> "+user.getRoles());
//            System.out.println("========> "+("sreeram".equals(username)));
//            
//           return user;
//            
//        } catch (Exception e) {
//            throw new InternalAuthenticationServiceException("Authentication failed", e);
//        }
//    }
    
    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        System.out.println("Looking for user: " + username);
        
        // List all users for debugging
        List<User> allUsers = userRepository.findAll();
        System.out.println("All users in DB: " + allUsers.stream().map(User::getUsername).collect(Collectors.toList()));
        
        Optional<User> userOpt = userRepository.findByUsername(username);
        
        if (userOpt.isEmpty()) {
            throw new UsernameNotFoundException("User not found: " + username + ". Available users: " + 
                allUsers.stream().map(User::getUsername).collect(Collectors.toList()));
        }
        
        return userOpt.get();
    }
}
