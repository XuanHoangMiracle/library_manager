package com.example.demo.dto.user;

import com.example.demo.constant.LengthStaff;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateUserRequest {
    @NotBlank
    @Size(max = LengthStaff.FULL_NAME_MAX_LENGTH)
    private String name;

    @Size(max = LengthStaff.STAFF_EMAIL_MAX_LENGTH)
    private String address;

    @Size(max = LengthStaff.USER_ROLE_MAX_LENGTH)
    private String phone;
}
