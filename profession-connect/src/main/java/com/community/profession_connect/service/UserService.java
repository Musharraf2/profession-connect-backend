package com.community.profession_connect.service;


import com.community.profession_connect.dto.LoginRequest;
import com.community.profession_connect.dto.RegistrationRequest;
import com.community.profession_connect.dto.UserDashboardResponse;
import com.community.profession_connect.model.User;
import com.community.profession_connect.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String registerUser(RegistrationRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already exists";
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword()); // Hashing password
        user.setProfession(request.getProfession());

        userRepository.save(user);
        return "User registered successfully";
    }
    public String loginUser(LoginRequest request) {
        return userRepository.findByEmail(request.getEmail())
                .map(user -> {
                    if (user.getPassword().equals(request.getPassword())) {
                        return "Login successful";
                    } else {
                        return "Invalid password";
                    }
                })
                .orElse("User not found");
    }


    public UserDashboardResponse getDashboard(String email) {
        return userRepository.findByEmail(email)
                .map(user -> {
                    UserDashboardResponse response = new UserDashboardResponse();
                    response.setName(user.getName());
                    response.setEmail(user.getEmail());
                    response.setProfession(user.getProfession());
                    return response;
                })
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

}
