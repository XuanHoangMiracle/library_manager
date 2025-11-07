package com.example.demo.service.Staffs;

import com.example.demo.dto.staff.CreateStaffRequest;
import com.example.demo.dto.staff.StaffResponse;
import com.example.demo.dto.staff.UpdateStaffRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface IStaffService {
    Page<StaffResponse> getAllStaff(Pageable pageable);

    StaffResponse getStaffByID(UUID staff_id);

    StaffResponse createStaff(CreateStaffRequest request);

    StaffResponse updateStaff(UUID staff_id, UpdateStaffRequest request);

    StaffResponse deleteStaff(UUID staff_id);
}

