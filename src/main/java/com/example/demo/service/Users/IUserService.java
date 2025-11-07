package com.example.demo.service.Users;

import com.example.demo.dto.user.CreateUserRequest;
import com.example.demo.dto.user.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface IUserService {
    Page<UserResponse> getAllUser(Pageable pageable);

    UserResponse getById(UUID id);

    UserResponse createUser(CreateUserRequest request);
}
