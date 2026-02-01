package com.example.login.service.impl;

import org.springframework.stereotype.Service;

import com.example.login.dto.LoginRequest;
import com.example.login.dto.LoginResponse;
import com.example.login.service.LoginService;

@Service("v1")
public class LoginServiceV1 implements LoginService {

    @Override
    public LoginResponse login(LoginRequest request) {
        System.out.println("LoginServiceV1.login() called");
        return LoginResponse.builder().token("token-v1").message("User logged in successfully").build();
    }
}
