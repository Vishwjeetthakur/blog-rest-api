package com.vishwajeet.blog_rest_api.controller;

import com.vishwajeet.blog_rest_api.dtos.JwtAuthResponse;
import com.vishwajeet.blog_rest_api.dtos.LoginDto;
import com.vishwajeet.blog_rest_api.dtos.RegisterDto;
import com.vishwajeet.blog_rest_api.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Authentication Resource", description = "REST APIs for User Registration and Login")
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }


    @Operation(summary = "User Login / Sign In REST API", description = "Authenticates credentials and returns a JWT Bearer token")
    @ApiResponse(responseCode = "200", description = "Http Status 200 SUCCESS - Token generated")
    @ApiResponse(responseCode = "400", description = "Http Status 400 Bad Request - Validation error")
    @ApiResponse(responseCode = "401", description = "Http Status 401 Unauthorized - Invalid credentials")
    @PostMapping(value = {"/login", "/signin"})
    public ResponseEntity<JwtAuthResponse> login(@Valid @RequestBody LoginDto loginDto) {
        String token = authService.login(loginDto);
        JwtAuthResponse jwtAuthResponse = new JwtAuthResponse();
        jwtAuthResponse.setAccessToken(token);
        return ResponseEntity.ok(jwtAuthResponse);
    }

    @Operation(summary = "User Registration / Sign Up REST API", description = "Registers a new user account into the database")
    @ApiResponse(responseCode = "201", description = "Http Status 201 CREATED - User registered successfully")
    @ApiResponse(responseCode = "400", description = "Http Status 400 Bad Request - Username or email already exists / Validation failure")
    @PostMapping(value = {"/register", "/signup"})
    public ResponseEntity<String> register(@Valid @RequestBody RegisterDto registerDto) {
        String response = authService.register(registerDto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);    }
}
