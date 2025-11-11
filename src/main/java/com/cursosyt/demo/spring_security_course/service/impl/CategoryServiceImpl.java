package com.cursosyt.demo.spring_security_course.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.cursosyt.demo.spring_security_course.reposotory.ICategoryRepository;
import com.cursosyt.demo.spring_security_course.service.ICategoriService;

import com.cursosyt.demo.spring_security_course.dto.CaregoryDTO;
import com.cursosyt.demo.spring_security_course.entity.Category;
import com.cursosyt.demo.spring_security_course.exception.ObjectNotFoundException;





@Service
public class CategoryServiceImpl  implements ICategoriService {


	@Autowired
	private ICategoryRepository categoryRepository;

	@Override
	public Page<Category> findAll(Pageable pageable) {
		
		return categoryRepository.findAll(pageable);
	}

	@Override
	public Optional<Category> findById(Long categoryId) {
		
		return categoryRepository.findById(categoryId);
	}

	@Override
	public Category createOne(CaregoryDTO categoryDTO) {
		
		Category category = new Category();
		category.setName(categoryDTO.getName());
		category.setStatus(Category.CategoryStatus.ENABLED);
		
		return categoryRepository.save(category);	
	}

	@Override
	public Category updateOneById(Long categoryId, CaregoryDTO categoryDTO) {
		
		Category categoryFromDB = categoryRepository.findById(categoryId).orElseThrow(()-> new ObjectNotFoundException("Category not found"));
		categoryFromDB.setName(categoryDTO.getName());
		

		return categoryRepository.save(categoryFromDB);
	}

	@Override
	public Category disableOneById(Long categoryId) {
		
		Category categoryFromDB = categoryRepository.findById(categoryId).orElseThrow(()-> new ObjectNotFoundException("Category not found"));
		categoryFromDB.setStatus(Category.CategoryStatus.DISABLED);
		return categoryRepository.save(categoryFromDB);
	} 

}
