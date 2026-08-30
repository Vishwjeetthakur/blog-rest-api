package com.vishwajeet.blog_rest_api.dtos;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;
@Schema(description = "Post Data Transfer Object Model Information")
@Data
public class PostDto {

    @Schema(description = "Blog Post unique identifier", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Blog Post Title", example = "Getting Started with Spring Boot 3")
    @NotEmpty
    @Size(min = 2, message = "Post title should have at least 2 characters")
    private String title;

    @Schema(description = "Short summary of the blog post", example = "A step-by-step guide to setting up modern Spring Boot applications")
    @NotEmpty
    @Size(min = 10, message = "Post description should have at least 10 characters")
    private String description;

    @Schema(description = "Full article content or markdown body", example = "Spring Boot makes it easy to create stand-alone, production-grade Spring-based Applications...")
    @NotEmpty
    private String content;

    @Schema(description = "List of comments associated with the post", accessMode = Schema.AccessMode.READ_ONLY)
    private Set<CommentDto> comments;

    @Schema(description = "Foreign key ID of the associated Category", example = "1")
    @NotNull(message = "Category ID is required")
    private Long categoryId;
}
