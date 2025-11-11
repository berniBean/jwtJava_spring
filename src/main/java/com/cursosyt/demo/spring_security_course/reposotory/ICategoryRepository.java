package com.cursosyt.demo.spring_security_course.reposotory;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cursosyt.demo.spring_security_course.entity.Category;

public interface ICategoryRepository extends JpaRepository<Category, Long> {

}
