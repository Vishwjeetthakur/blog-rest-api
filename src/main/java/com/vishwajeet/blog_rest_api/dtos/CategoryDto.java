package com.vishwajeet.blog_rest_api.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Schema(description = "Category Data Transfer Object Model Information")
@Data
public class CategoryDto {
    @Schema(description = "Category unique identifier", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Unique name of the category", example = "Software Engineering")
    @NotEmpty(message = "Category name should not be null or empty")
    private String name;

    @Schema(description = "Brief description of what topics the category covers", example = "Articles, guides, and updates related to backend systems and architecture.")
    @NotEmpty(message = "Category description should not be null or empty")
    private String description;
}
