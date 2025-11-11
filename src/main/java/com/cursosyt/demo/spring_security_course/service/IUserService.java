package com.cursosyt.demo.spring_security_course.service;


import com.cursosyt.demo.spring_security_course.entity.User;

import java.util.Optional;

import com.cursosyt.demo.spring_security_course.dto.SaveUser;

public interface IUserService {
    User registerOneCostumer(SaveUser newUser);
    Optional<User> findByUsername(String username);
    
}
