package com.cursosyt.demo.spring_security_course.dto;

import java.io.Serializable;

import jakarta.validation.constraints.NotBlank;

public class CaregoryDTO implements Serializable {
    
    @NotBlank
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
