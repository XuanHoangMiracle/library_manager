package com.example.demo.controller;

import com.example.demo.dto.staff.CreateStaffRequest;
import com.example.demo.dto.staff.StaffResponse;
import com.example.demo.dto.staff.UpdateStaffRequest;
import com.example.demo.mapper.IStaffMapper;
import com.example.demo.model.Staffs;
import com.example.demo.service.Staffs.IStaffService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("${api.prefix}/staff")
@RequiredArgsConstructor
public class StaffController {
    private final IStaffService staffService;

    @GetMapping
    public ResponseEntity<Page<StaffResponse>> getAll(Pageable pageable){
        Page<StaffResponse> staffResponses = staffService.getAllStaff(pageable);
        return ResponseEntity.ok(staffResponses);
    }

    @GetMapping("/{staff_id}")
    public ResponseEntity<StaffResponse> getById(@PathVariable UUID staff_id){
        StaffResponse response = staffService.getStaffByID(staff_id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<StaffResponse> createStaff(@Valid @RequestBody CreateStaffRequest req){
        StaffResponse response = staffService.createStaff(req);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{staff_id}")
    public ResponseEntity<StaffResponse> updateStaff(
            @PathVariable UUID staff_id,
            @Valid @RequestBody UpdateStaffRequest req){
        StaffResponse response = staffService.updateStaff(staff_id, req);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{staff_id}")
    public ResponseEntity<Void> delete(@PathVariable UUID staff_id) {
        staffService.deleteStaff(staff_id);
        return ResponseEntity.noContent().build();
    }
}