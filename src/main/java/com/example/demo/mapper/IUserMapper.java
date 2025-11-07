package com.example.demo.mapper;

import com.example.demo.dto.user.CreateUserRequest;
import com.example.demo.dto.user.UpdateUserRequest;
import com.example.demo.dto.user.UserResponse;
import com.example.demo.model.Users;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface IUserMapper {

    Users toEntity(CreateUserRequest request);

    UserResponse toResponse(Users entity);

    void updateEntityFromDto(UpdateUserRequest request, @MappingTarget Users existingUser);
}
