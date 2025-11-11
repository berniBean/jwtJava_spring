package com.cursosyt.demo.spring_security_course.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.cursosyt.demo.spring_security_course.dto.CaregoryDTO;
import com.cursosyt.demo.spring_security_course.entity.Category;
import com.cursosyt.demo.spring_security_course.service.ICategoriService;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/categories")
public class CategoryController {


        @Autowired
    private ICategoriService categorieService;
    
    @GetMapping
    public ResponseEntity<Page<Category>> findAll(Pageable pageable){

        Page<Category> CateogryPage = categorieService.findAll(pageable);

        if(CateogryPage.hasContent()){
            return ResponseEntity.ok(CateogryPage);
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<Category> findById(@PathVariable Long categoryId){

        Optional<Category> product = categorieService.findById(categoryId);

        if(product.isPresent() ){
            return ResponseEntity.ok(product.get());
        }

        return ResponseEntity.notFound().build();
    }
    
    @PostMapping
    public ResponseEntity<Category> createOne(@RequestBody @Valid CaregoryDTO categoryDTO){
        Category category = categorieService.createOne(categoryDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(category);
    }


    @PutMapping("/{categoryId}")
    public ResponseEntity<Category> updateOneById(@PathVariable Long categoryId, 
                                    @RequestBody @Valid CaregoryDTO caregoryDTO){
        
        Category category = categorieService.updateOneById(categoryId, caregoryDTO);
        
        return ResponseEntity.ok(category);
    }

    @PutMapping("/{categoryId}/disabled")
    public ResponseEntity<Category> disableOneByID(@PathVariable Long categoryId){
        
        Category category = categorieService.disableOneById(categoryId);
        
        return ResponseEntity.ok(category);
    }

}
