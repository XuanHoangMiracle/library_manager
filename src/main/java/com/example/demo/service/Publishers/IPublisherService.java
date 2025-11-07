package com.example.demo.service.Publishers;

import com.example.demo.dto.publisher.CreatePublisherRequest;
import com.example.demo.dto.publisher.PublisherResponse;
import com.example.demo.dto.publisher.UpdatePublisherRequest;
import com.example.demo.model.Publisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface IPublisherService {
    Page<Publisher> getAllPublisher(Pageable pageable);
    PublisherResponse getPublisherById(UUID id);

    Page<PublisherResponse> findByName(String name,Pageable pageable);
    PublisherResponse createPublisher(CreatePublisherRequest request);
    PublisherResponse updatePublisher(UUID id, UpdatePublisherRequest request);
    void deletePublisher(UUID id);
}
