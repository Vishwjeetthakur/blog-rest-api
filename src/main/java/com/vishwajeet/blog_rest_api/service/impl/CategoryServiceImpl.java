package com.vishwajeet.blog_rest_api.service.impl;

import com.vishwajeet.blog_rest_api.dtos.CategoryDto;
import com.vishwajeet.blog_rest_api.entity.Category;
import com.vishwajeet.blog_rest_api.exception.BlogAPIException;
import com.vishwajeet.blog_rest_api.exception.ResourceNotFoundException;
import com.vishwajeet.blog_rest_api.repository.CategoryRepository;
import com.vishwajeet.blog_rest_api.service.CategoryService;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final ModelMapper mapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, ModelMapper mapper) {
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public CategoryDto addCategory(CategoryDto categoryDto) {
        Category category = mapToCategory(categoryDto);
       return mapToCategoryDto(categoryRepository.save(category));
    }

    @Override
    public CategoryDto getCategory(Long id) {
       Category category= categoryRepository.findById(id).orElseThrow(()->
               new ResourceNotFoundException("Category" ,"id" , id));

       return mapToCategoryDto(category);
    }

    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto, Long id) {
        Category category= categoryRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("Category" ,"id" , id));

        category.setName(categoryDto.getName());
        category.setDescription(categoryDto.getDescription());

        return mapToCategoryDto(categoryRepository.save(category));
    }

    @Override
    public void deleteCategory(Long id) {
        Category category= categoryRepository.findById(id).orElseThrow(()->
                new ResourceNotFoundException("Category" ,"id" , id));

        categoryRepository.delete(category);
    }

    private Category mapToCategory(CategoryDto categoryDto){
        return mapper.map(categoryDto,Category.class);
    }
    private CategoryDto mapToCategoryDto(Category category){
        return mapper.map(category,CategoryDto.class);
    }
}
