package com.example.demo.dto.staff;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.UUID;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StaffResponse {
    UUID staff_id;
    String full_name;
    String email;
    String role;
}
