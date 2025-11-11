package com.cursosyt.demo.spring_security_course.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.cursosyt.demo.spring_security_course.dto.CaregoryDTO;
import com.cursosyt.demo.spring_security_course.entity.Category; // <-- Add this import

public interface ICategoriService {
    Page<Category> findAll(Pageable pageable);
    Optional<Category> findById(Long categoryId);
    Category createOne(CaregoryDTO categoryDTO);
    Category updateOneById(Long categoryId, CaregoryDTO categoryDTO);
    Category disableOneById(Long categoryId);
}
