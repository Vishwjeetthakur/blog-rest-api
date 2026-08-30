package com.vishwajeet.blog_rest_api.service;

import com.vishwajeet.blog_rest_api.dtos.CategoryDto;

public interface CategoryService {
    CategoryDto addCategory(CategoryDto categoryDto);
    CategoryDto getCategory(Long id);
    CategoryDto updateCategory(CategoryDto categoryDto,Long id);
    void deleteCategory(Long id);
}
