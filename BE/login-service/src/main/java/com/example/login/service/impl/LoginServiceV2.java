package com.example.login.service.impl;

import org.springframework.stereotype.Service;

import com.example.login.dto.LoginRequest;
import com.example.login.dto.LoginResponse;
import com.example.login.service.LoginService;

@Service("v2")
public class LoginServiceV2 implements LoginService {

    @Override
    public LoginResponse login(LoginRequest request) {
        System.out.println("LoginServiceV2.login() called");
        return LoginResponse.builder().token("token-v2").message("User logged in successfully").build();
    }
}
