
package com.example.demo.dto.staff;

import com.example.demo.constant.LengthStaff;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateStaffRequest {
    @NotBlank
    @Size(max = LengthStaff.FULL_NAME_MAX_LENGTH)
    private String full_name;

    @Size(max = LengthStaff.STAFF_EMAIL_MAX_LENGTH)
    private String email;

    @Size(max = LengthStaff.USER_ROLE_MAX_LENGTH)
    private String role;
}
