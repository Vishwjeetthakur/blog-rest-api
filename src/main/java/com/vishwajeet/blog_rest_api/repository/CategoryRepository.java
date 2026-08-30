package com.vishwajeet.blog_rest_api.repository;

import com.vishwajeet.blog_rest_api.dtos.CategoryDto;
import com.vishwajeet.blog_rest_api.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
    CategoryDto findByName(String name);
}
