package com.example.login.service;

import com.example.login.dto.LoginRequest;
import com.example.login.dto.LoginResponse;

public interface LoginService {
    LoginResponse login(LoginRequest request);
}
