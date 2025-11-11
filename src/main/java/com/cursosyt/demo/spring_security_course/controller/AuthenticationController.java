package com.cursosyt.demo.spring_security_course.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import com.cursosyt.demo.spring_security_course.dto.AuthenticationResponse;
import com.cursosyt.demo.spring_security_course.dto.AuthenticationRequest;
import com.cursosyt.demo.spring_security_course.service.auth.AuthenticationService;
import com.cursosyt.demo.spring_security_course.entity. User;


import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/auth")
public class AuthenticationController {


    @Autowired
    private AuthenticationService authenticationService;

    @GetMapping("/validate-token")
    public ResponseEntity<Boolean> validate(@RequestParam String jwt) {
        boolean isValid = authenticationService.validateToken(jwt);
        return ResponseEntity.ok(isValid);
    }
    


   @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(
                @RequestBody @Valid   AuthenticationRequest requestAuthentication) {
       AuthenticationResponse response =  authenticationService.login(requestAuthentication);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/profile")
    public ResponseEntity<User> findMyProfile(){
        User user = authenticationService.findLoggionUser();
        return ResponseEntity.ok(user);
    }
}
