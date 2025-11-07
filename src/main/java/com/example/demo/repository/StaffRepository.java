package com.example.demo.repository;

import com.example.demo.model.Staffs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface StaffRepository extends JpaRepository<Staffs, UUID> {
    @Query(value = "SELECT * FROM staffs WHERE full_name = :full_name", nativeQuery = true)
    Optional<Staffs> timTheoTen(String full_name);

    @Query(value = "SELECT * FROM staffs WHERE staff_id = :id AND deleted = FALSE", nativeQuery = true)
    Optional<Staffs> findActiveById(UUID id);

}
