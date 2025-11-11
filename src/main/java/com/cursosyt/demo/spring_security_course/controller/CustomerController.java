package com.cursosyt.demo.spring_security_course.controller;

import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.cursosyt.demo.spring_security_course.service.auth.AuthenticationService;
import com.cursosyt.demo.spring_security_course.dto.*;


@RestController
@RequestMapping("/customers")
public class CustomerController {


    @Autowired
    private AuthenticationService authService;


    @PostMapping
    public ResponseEntity<RegisteredUser>  registerOne(@RequestBody @Valid SaveUser newUser) {

        RegisteredUser registeredUser = authService.registerOneCostumer(newUser);

        return ResponseEntity.status(HttpStatus.CREATED).body(registeredUser);
    }
    
}
