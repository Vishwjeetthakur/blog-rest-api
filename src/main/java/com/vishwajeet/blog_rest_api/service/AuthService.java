package com.vishwajeet.blog_rest_api.service;

import com.vishwajeet.blog_rest_api.dtos.LoginDto;
import com.vishwajeet.blog_rest_api.dtos.RegisterDto;

public interface AuthService {

    String login(LoginDto loginDto);
    String register (RegisterDto registerDto);

}
