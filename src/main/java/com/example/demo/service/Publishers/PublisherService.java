package com.example.demo.service.Publishers;

import com.example.demo.dto.publisher.CreatePublisherRequest;
import com.example.demo.dto.publisher.PublisherResponse;
import com.example.demo.dto.publisher.UpdatePublisherRequest;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.IDNotFoundException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.IPublisherMapper;
import com.example.demo.model.Publisher;
import com.example.demo.repository.PublisherRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PublisherService implements IPublisherService {
    private final PublisherRepository publisherRepository;
    private final IPublisherMapper publisherMapper;

    @Override
    @Transactional(readOnly = true)
    public Page<Publisher> getAllPublisher(Pageable pageable) {
       Page<Publisher> publishers = publisherRepository.findAll(pageable);
        return publishers;
    }

    @Override
    @Transactional(readOnly = true)
    public PublisherResponse getPublisherById(UUID id) {
        log.info("Fetching publisher with id: {}", id);
        Publisher publisher = publisherRepository.findById(id)
                .orElseThrow(() -> new IDNotFoundException(
                        "Publisher not found with id: " + id));
        return publisherMapper.toResponse(publisher);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PublisherResponse> findByName(String name, Pageable pageable) {
        log.info("Fetching publishers with name containing: {}", name);

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Publisher name cannot be null or empty");
        }

        Page<Publisher> publishers = publisherRepository.findByNameContainingIgnoreCase(name.trim(), pageable);

        if (publishers.isEmpty()) {
            log.warn("No publishers found with name containing: {}", name);
        }

        return publishers.map(publisherMapper::toResponse);
    }

    @Override
    public PublisherResponse createPublisher(CreatePublisherRequest request) {
        log.info("Creating publisher with name: {}", request.getName());

        if (publisherRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException(
                    "Publisher already exists with name: " + request.getName());
        }

        Publisher publisher = publisherMapper.toEntity(request);
        Publisher savedPublisher = publisherRepository.save(publisher);

        log.info("Publisher created successfully with id: {}", savedPublisher.getPublisher_id());
        return publisherMapper.toResponse(savedPublisher);
    }

    @Override
    public PublisherResponse updatePublisher(UUID id, UpdatePublisherRequest request) {
        Publisher existingPublisher = publisherRepository.findById(id)
                .orElseThrow(() -> new IDNotFoundException("Publisher not found"));

        if (request.getName() != null
                && !existingPublisher.getName().equals(request.getName())
                && publisherRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Name exists");
        }
        publisherMapper.updateEntityFromDto(request, existingPublisher);

        Publisher saved = publisherRepository.save(existingPublisher);
        return publisherMapper.toResponse(saved);
    }

    @Override
    public void deletePublisher(UUID id) {
        log.info("Deleting publisher with id: {}", id);

        if (!publisherRepository.existsById(id)) {
            throw new IDNotFoundException(
                    "Publisher not found with id: " + id);
        }

        publisherRepository.deleteById(id);

        log.info("Publisher deleted successfully with id: {}", id);
    }
}
