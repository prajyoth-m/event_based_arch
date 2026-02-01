package com.example.login.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.*;

import com.example.login.dto.LoginRequest;
import com.example.login.dto.LoginResponse;
import com.example.login.service.LoginService;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class LoginController {

    @Autowired
    private ApplicationContext applicationContext;

    @PostMapping("/{version}/login")
    public LoginResponse login(@PathVariable String version, @RequestBody LoginRequest request) {
        LoginService loginService = applicationContext.getBean(version, LoginService.class);
        return loginService.login(request);
    }
}
