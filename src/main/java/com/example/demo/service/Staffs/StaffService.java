package com.example.demo.service.Staffs;

import com.example.demo.dto.publisher.PublisherResponse;
import com.example.demo.dto.publisher.UpdatePublisherRequest;
import com.example.demo.dto.staff.CreateStaffRequest;
import com.example.demo.dto.staff.StaffResponse;
import com.example.demo.dto.staff.UpdateStaffRequest;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.IDNotFoundException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.IStaffMapper;
import com.example.demo.model.Publisher;
import com.example.demo.model.Staffs;
import com.example.demo.repository.StaffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StaffService implements IStaffService {
    private final StaffRepository staffRepository;
    private final IStaffMapper staffMapper;

    @Override
    public Page<StaffResponse> getAllStaff(Pageable pageable){
        Page<Staffs> staffs = staffRepository.findAll(pageable);
        return staffs.map(staffMapper::toResponse);
    }

    @Override
    public StaffResponse getStaffByID(UUID staff_id){
        Staffs staff = staffRepository.findById(staff_id)
                .orElseThrow(() -> new ResourceNotFoundException("Id not found"));
        return staffMapper.toResponse(staff);
    }

    @Override
    public StaffResponse createStaff(CreateStaffRequest request) {
        Optional<Staffs> staffsOpt = staffRepository.timTheoTen(request.getFull_name());
        if (staffsOpt.isPresent()) {
            throw new DuplicateResourceException("Name is existed");
        }

        Staffs createdStaff = staffMapper.toEntity(request);
        Staffs saved = staffRepository.save(createdStaff);

        return staffMapper.toResponse(saved);
    }

    @Override
    public StaffResponse updateStaff(UUID id, UpdateStaffRequest request) {
        Staffs existingStaff = staffRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff not found"));

        if (request.getFull_name() != null
                && !existingStaff.getFull_name().equals(request.getFull_name())
                && staffRepository.timTheoTen(request.getFull_name()).isPresent()) {
            throw new DuplicateResourceException("Name exists");
        }

        staffMapper.updateEntityFromDto(request, existingStaff);
        Staffs saved = staffRepository.save(existingStaff);

        return staffMapper.toResponse(saved);
    }

    @Override
    public StaffResponse deleteStaff(UUID staff_id) {
        Staffs existing = staffRepository.findActiveById(staff_id)
                .orElseThrow(() -> new IDNotFoundException("Id not found"));
        existing.setDeleted(true);
        Staffs saved = staffRepository.save(existing);

        return staffMapper.toResponse(saved);
    }
}
