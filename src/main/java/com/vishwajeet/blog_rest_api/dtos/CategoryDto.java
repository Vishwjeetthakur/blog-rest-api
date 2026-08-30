package com.vishwajeet.blog_rest_api.dtos;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class CategoryDto {
    private Long id;

    @NotEmpty(message = "Category name should not be null or empty")
    private String name;

    @NotEmpty(message = "Category description should not be null or empty")
    private String description;
}
