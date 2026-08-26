package com.vishwajeet.blog_rest_api.dtos;

import jakarta.persistence.GeneratedValue;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginDto {
    @NotEmpty(message = "usernameOrEmail should not be null or empty")
    private String usernameOrEmail;
    @NotEmpty(message = "password should not be null or empty")
    private String password;
}
