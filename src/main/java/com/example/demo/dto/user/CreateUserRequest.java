package com.example.demo.dto.user;

import com.example.demo.constant.FieldLength;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateUserRequest {
    @NotBlank
    @Size(max = FieldLength.USER_NAME_MAX_LENGTH)
    String name;

    @Size(max = FieldLength.USER_ADDRESS_MAX_LENGTH)
    String address;

    @Size(max = FieldLength.USER_PHONE_MAX_LENGTH)
    String phone;
}
