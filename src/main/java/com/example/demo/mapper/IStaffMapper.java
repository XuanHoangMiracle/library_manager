package com.example.demo.mapper;

import com.example.demo.dto.staff.CreateStaffRequest;
import com.example.demo.dto.staff.StaffResponse;
import com.example.demo.dto.staff.UpdateStaffRequest;
import com.example.demo.model.Staffs;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface IStaffMapper {

    Staffs toEntity(CreateStaffRequest request);
    StaffResponse toResponse(Staffs entity);

    void updateEntityFromDto(UpdateStaffRequest request, @MappingTarget Staffs existingStaff);
}
