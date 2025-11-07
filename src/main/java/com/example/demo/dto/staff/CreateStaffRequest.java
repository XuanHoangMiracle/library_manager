package com.example.demo.dto.staff;

import com.example.demo.constant.LengthStaff;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateStaffRequest {
    @NotBlank
    @Size(max = LengthStaff.FULL_NAME_MAX_LENGTH)
    String full_name;

    @Size(max = LengthStaff.STAFF_EMAIL_MAX_LENGTH)
    String email;

    @Size(max = LengthStaff.USER_ROLE_MAX_LENGTH)
    String role;
}
