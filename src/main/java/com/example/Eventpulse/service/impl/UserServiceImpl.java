package com.example.Eventpulse.service.impl;


import com.example.Eventpulse.dto.UserRequest;
import com.example.Eventpulse.dto.UserResponse;
import com.example.Eventpulse.entity.UserEntity;
import com.example.Eventpulse.exception.ResourceNotFoundException;
import com.example.Eventpulse.repository.UserRepository;
import com.example.Eventpulse.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        UserEntity userEntity = new UserEntity();
        userEntity.setName(userRequest.getName());
        userEntity.setEmail(userRequest.getEmail());
        userEntity.setRole(userRequest.getRole());

        UserEntity savedUser = userRepository.save(userEntity);
        return mapToResponse(savedUser);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        List<UserEntity> users = userRepository.findAll();
        return users.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public UserResponse getUserById(String id) {
        // Find the user first
        UserEntity user = userRepository.findById(id).orElse(null);

        // Throw exception manually if not found (avoids orElseThrow complexity)
        if (user == null) {
            throw createUserNotFoundException(id);
        }

        return mapToResponse(user);
    }

    // Helper method to create the exception separately
    private ResourceNotFoundException createUserNotFoundException(String id) {
        return new ResourceNotFoundException("User not found with id: " + id);
    }

    // Helper method for mapping
    private UserResponse mapToResponse(UserEntity userEntity) {
        return new UserResponse(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getEmail(),
                userEntity.getRole()
        );
    }
}