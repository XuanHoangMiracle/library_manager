package com.example.demo.service.Users;

import com.example.demo.dto.user.CreateUserRequest;
import com.example.demo.dto.user.UserResponse;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.IDNotFoundException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.IUserMapper;
import com.example.demo.model.Users;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
    private final UserRepository userRepository;
    private final IUserMapper userMapper;

    @Override
    public Page<UserResponse> getAllUser(Pageable pageable) {
        Page<Users> users = userRepository.findAll(pageable);
        return users.map(userMapper::toResponse);
    }

    @Override
    public UserResponse getById(UUID id) {
        Users user = userRepository.findById(id)
                .orElseThrow(() -> new IDNotFoundException("Id not found"));
        return userMapper.toResponse(user);
    }

    @Override
    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.timTheoDT(request.getPhone()).isPresent()) {
            throw new DuplicateResourceException("Phone existed");
        }

        Users createdUser = userMapper.toEntity(request);
        Users saved = userRepository.save(createdUser);

        return userMapper.toResponse(saved);
    }
}
