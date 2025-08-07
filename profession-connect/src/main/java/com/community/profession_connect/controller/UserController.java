package com.community.profession_connect.controller;

import com.community.profession_connect.dto.LoginRequest;
import com.community.profession_connect.dto.RegistrationRequest;
import com.community.profession_connect.dto.UserDashboardResponse;
import com.community.profession_connect.model.User;
import com.community.profession_connect.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin // Add this if you are testing with frontend later
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String registerUser(@RequestBody RegistrationRequest request) {
        return userService.registerUser(request);
    }
    @PostMapping("/login")
    public String loginUser(@RequestBody LoginRequest request) {
        return userService.loginUser(request);
    }
    @GetMapping("/dashboard/{email}")
    public UserDashboardResponse getDashboard(@PathVariable String email) {
        return userService.getDashboard(email);
    }

}
