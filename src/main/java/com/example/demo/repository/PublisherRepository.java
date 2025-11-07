package com.example.demo.repository;

import com.example.demo.model.Publisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface PublisherRepository extends JpaRepository<Publisher, UUID> {
    Page<Publisher> findByNameContainingIgnoreCase(String name, Pageable pageable);
    boolean existsByName(String name);

    Page<Publisher> findAll(Pageable pageable);

}
