package com.example.Eventpulse.service;


import com.example.Eventpulse.dto.UserRequest;
import com.example.Eventpulse.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserRequest userRequest);
    List<UserResponse> getAllUsers();
    UserResponse getUserById(String id);
}