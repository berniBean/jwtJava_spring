package com.cursosyt.demo.spring_security_course.service.impl;

import java.util.Optional;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.cursosyt.demo.spring_security_course.dto.SaveProductDTO;
import com.cursosyt.demo.spring_security_course.entity.Product;
import com.cursosyt.demo.spring_security_course.exception.ObjectNotFoundException;
import com.cursosyt.demo.spring_security_course.entity.Category;
import com.cursosyt.demo.spring_security_course.reposotory.IProductRepository;
import com.cursosyt.demo.spring_security_course.service.IProductService;


@Service
public class ProductServiceImpl implements IProductService {


    @Autowired
    private IProductRepository productRepository;

    @Override
    public Product createOne(SaveProductDTO productDTO) {
        
        Product product = new Product();
        product.setName(productDTO.getName());    
        product.setPrice(productDTO.getPrice());
        product.setStatus(Product.ProductStatus.ENABLED);


        Category category = new Category();
        category.setId(productDTO.getCategoryId());
        product.setCategory(category);

        return  productRepository.save(product);
    }



    @Override
    public Page<Product> findAll(Pageable pageable) {
        
        return  productRepository.findAll(pageable);
    }

    @Override
    public Optional<Product> findById(Long productId) {
        
        return  productRepository.findById(productId);
    }

    @Override
    public Product updateOneById(Long productId, SaveProductDTO saveProduct) {
        Product productFromDB = productRepository.findById(productId)
                        .orElseThrow( () -> new ObjectNotFoundException("Product not found with id " + productId));

        productFromDB.setName(saveProduct.getName());
        productFromDB.setPrice(saveProduct.getPrice());

        Category category = new Category();
        category.setId(saveProduct.getCategoryId());
        productFromDB.setCategory(category);

        return productRepository.save(productFromDB);
    }

    @Override
    public Product disableOneById(Long productId) {
        
        Product productFromDB = productRepository.findById(productId).orElseThrow(()-> new ObjectNotFoundException("Product not found"));

        productFromDB.setStatus(Product.ProductStatus.DISABLED);
        return  productRepository.save(productFromDB);
    }

}