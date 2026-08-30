package com.vishwajeet.blog_rest_api.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Comment Data Transfer Object Model Information")
@Data
public class CommentDto {
    @Schema(description = "Comment unique identifier", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Name of the person posting the comment", example = "Alex Mercer")
    @NotEmpty(message = "Name should not be null or empty")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;

    @Schema(description = "Email address of the commenter", example = "alex.mercer@example.com")
    @NotEmpty(message = "Email should not be null or empty")
    @Email(message = "Email address must be valid")
    private String email;

    @Schema(description = "Main content or body of the comment", example = "This was a really helpful breakdown of the architecture.")
    @NotEmpty(message = "Comment body should not be null or empty")
    @Size(min = 10, max = 500, message = "Comment body must be between 10 and 500 characters")
    private String body;
}
