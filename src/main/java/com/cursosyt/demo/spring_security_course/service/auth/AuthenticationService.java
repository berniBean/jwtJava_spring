package com.cursosyt.demo.spring_security_course.service.auth;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import com.cursosyt.demo.spring_security_course.dto.*;
import com.cursosyt.demo.spring_security_course.entity.User;
import com.cursosyt.demo.spring_security_course.service.IUserService;

@Service
public class AuthenticationService {


    @Autowired
    private IUserService userService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private  AuthenticationManager authenticationManager;



    public RegisteredUser registerOneCostumer(SaveUser newUser) {
        User user = userService.registerOneCostumer(newUser);

        RegisteredUser registeredUser = new RegisteredUser();
        registeredUser.setId(user.getId());
        registeredUser.setUsername(user.getUsername());
        registeredUser.setName(user.getName());
        registeredUser.setRole(user.getRole().name());


        String jwt = jwtService.generateToken(user,generateExtraClaims(user));
        registeredUser.setJwt(jwt);

        return registeredUser;
    }

    private Map<String, Object> generateExtraClaims(User user) {
        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("name", user.getName());
        extraClaims.put("role", user.getRole().name());
        extraClaims.put("authorities", user.getAuthorities());
        return extraClaims;
    }


    public AuthenticationResponse login(AuthenticationRequest authRequest) {

        Authentication authentication = new UsernamePasswordAuthenticationToken(
            authRequest.getUserName(),
            authRequest.getPassword()
        );




        authenticationManager.authenticate(authentication);

        UserDetails user =  userService.findByUsername(authRequest.getUserName()).get();

        String jwt = jwtService.generateToken(user, generateExtraClaims((User) user));

        AuthenticationResponse authResponse = new AuthenticationResponse();
        authResponse.setJwt(jwt);

        return authResponse;
        
    }

    public boolean validateToken(String jwt) {
        
        try {
            
            jwtService.extractUserName(jwt);
            return true;
            
        } catch (Exception e) {
            System.out.println("Invalid JWT: " + e.getMessage());
            return false;
        }
        
    }

    public User findLoggionUser() {

        Authentication authentication = (UsernamePasswordAuthenticationToken) SecurityContextHolder
            .getContext()
            .getAuthentication();

        String username = (String) authentication.getPrincipal();

            return userService.findByUsername(username)
                .orElseThrow(()-> new RuntimeException("User not found"));
       

    }
}
