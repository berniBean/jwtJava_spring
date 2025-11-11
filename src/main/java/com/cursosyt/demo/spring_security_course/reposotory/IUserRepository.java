package com.cursosyt.demo.spring_security_course.reposotory;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cursosyt.demo.spring_security_course.entity.User;
import java.util.Optional;



public interface IUserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}
