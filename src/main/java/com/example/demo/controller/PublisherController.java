package com.example.demo.controller;

import com.example.demo.dto.publisher.CreatePublisherRequest;
import com.example.demo.dto.publisher.PublisherResponse;
import com.example.demo.dto.publisher.UpdatePublisherRequest;
import com.example.demo.model.Publisher;
import com.example.demo.service.Publishers.IPublisherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("${api.prefix}/publishers")
@RequiredArgsConstructor
public class PublisherController {
    private final IPublisherService publisherService;

    @GetMapping
    public ResponseEntity<Page<Publisher>> getAllPublisher(Pageable pageable) {
        Page<Publisher> getPublisher = publisherService.getAllPublisher(pageable);
        return ResponseEntity.ok(getPublisher);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublisherResponse> getPublisherById(@PathVariable("id") UUID publisherId) {
        PublisherResponse response = publisherService.getPublisherById(publisherId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<Page<PublisherResponse>> findPublisherByName(
            @RequestParam("name") String name,
            Pageable pageable) {
        Page<PublisherResponse> response = publisherService.findByName(name, pageable);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<PublisherResponse> createPublisher(
            @Valid @RequestBody CreatePublisherRequest request) {
        PublisherResponse response = publisherService.createPublisher(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PublisherResponse> updatePublisher(
            @PathVariable("id") UUID publisherId,
            @Valid @RequestBody UpdatePublisherRequest request) {
        PublisherResponse response = publisherService.updatePublisher(publisherId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePublisher(@PathVariable("id") UUID publisherId) {
        publisherService.deletePublisher(publisherId);
        return ResponseEntity.noContent().build();
    }
}
