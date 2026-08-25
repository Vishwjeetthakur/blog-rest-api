package com.vishwajeet.blog_rest_api.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CommentDto {
    private long id;

    @NotEmpty(message = "Name should not be null or empty")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;

    @NotEmpty(message = "Email should not be null or empty")
    @Email(message = "Email address must be valid")
    private String email;

    @NotEmpty(message = "Comment body should not be null or empty")
    @Size(min = 10, max = 500, message = "Comment body must be between 10 and 500 characters")
    private String body;
}
