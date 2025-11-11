package com.cursosyt.demo.spring_security_course.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cursosyt.demo.spring_security_course.entity.Product;
import com.cursosyt.demo.spring_security_course.service.IProductService;
import com.cursosyt.demo.spring_security_course.dto.SaveProductDTO;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/products")
public class ProductController {
    
    @Autowired
    private IProductService productsService;
    
    @GetMapping
    public ResponseEntity<Page<Product>> findAll(Pageable pageable){

        Page<Product> productsPage = productsService.findAll(pageable);

        if(productsPage.hasContent()){
            return ResponseEntity.ok(productsPage);
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{productId}")
    public ResponseEntity<Product> findById(@PathVariable Long productId){

        Optional<Product> product = productsService.findById(productId);

        if(product.isPresent() ){
            return ResponseEntity.ok(product.get());
        }

        return ResponseEntity.notFound().build();
    }
    
    @PostMapping
    public ResponseEntity<Product> createOne(@RequestBody @Valid SaveProductDTO productDTO){
        Product product = productsService.createOne(productDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }


    @PutMapping("/{productId}")
    public ResponseEntity<Product> updateOneById(@PathVariable Long productId, 
                                            @RequestBody @Valid SaveProductDTO productDTO){
        
        Product product = productsService.updateOneById(productId, productDTO);
        
        return ResponseEntity.ok(product);
    }

    @PutMapping("/{productId}/disable")
    public ResponseEntity<Product> disableOneByID(@PathVariable Long productId){
        
        Product product = productsService.disableOneById(productId);
        
        return ResponseEntity.ok(product);
    }

}
