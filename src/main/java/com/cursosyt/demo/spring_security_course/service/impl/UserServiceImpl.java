package com.cursosyt.demo.spring_security_course.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cursosyt.demo.spring_security_course.dto.SaveUser;
import com.cursosyt.demo.spring_security_course.entity.User;
import com.cursosyt.demo.spring_security_course.exception.NewInvalidPasswordException;
import com.cursosyt.demo.spring_security_course.reposotory.IUserRepository;
import com.cursosyt.demo.spring_security_course.service.IUserService;
import com.cursosyt.demo.spring_security_course.util.Role;


@Service
public class UserServiceImpl implements IUserService {


    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User registerOneCostumer(SaveUser newUser) {

        validatePassword(newUser);



        User user = new User();
        user.setPassword(passwordEncoder.encode(newUser.getPassword()));
        user.setName(newUser.getName());
        user.setUsername(newUser.getUsername());
        user.setRole(Role.ROLE_CUSTOMER);

        return userRepository.save(user);
    }

    private void validatePassword(SaveUser newUser) {
        if(!newUser.getPassword().equals(newUser.getRepeatedPassword())) {
            throw new NewInvalidPasswordException("The password and the repeated password do not match");
        }
    }

    @Override
    public Optional<User> findByUsername(String username) {

        return userRepository.findByUsername(username);
    }

}
