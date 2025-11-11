package com.cursosyt.demo.spring_security_course.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.cursosyt.demo.spring_security_course.entity.Product;
import com.cursosyt.demo.spring_security_course.dto.SaveProductDTO;
import java.util.Optional;

public interface IProductService {
    Page<Product> findAll(Pageable pageable);
    Optional<Product> findById(Long productId);
    Product createOne(SaveProductDTO productDTO);
    Product updateOneById(Long productId, SaveProductDTO productDTO);
    Product disableOneById(Long productId);
}
