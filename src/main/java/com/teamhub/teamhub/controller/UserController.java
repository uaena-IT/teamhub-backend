package com.teamhub.teamhub.controller;

import com.teamhub.teamhub.dto.LoginRequest;
import com.teamhub.teamhub.dto.RegisterRequest;
import com.teamhub.teamhub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody RegisterRequest req) {
        return userService.register(req);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest req) {
        return userService.login(req);
    }
}