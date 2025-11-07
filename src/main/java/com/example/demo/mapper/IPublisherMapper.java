package com.example.demo.mapper;

import com.example.demo.dto.publisher.CreatePublisherRequest;
import com.example.demo.dto.publisher.PublisherResponse;
import com.example.demo.dto.publisher.UpdatePublisherRequest;
import com.example.demo.model.Publisher;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface IPublisherMapper {
    @Mapping(target = "publisher_id", ignore = true)
    @Mapping(target = "books", ignore = true)
    Publisher toEntity(CreatePublisherRequest request);

    @Mapping(target = "publisher_id", ignore = true)
    @Mapping(target = "books", ignore = true)
    Publisher toEntity(UpdatePublisherRequest request);

    @Mapping(source = "publisher_id", target = "publisherId")
    PublisherResponse toResponse(Publisher entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "publisher_id", ignore = true)
    @Mapping(target = "books", ignore = true)
    void updateEntityFromDto(UpdatePublisherRequest dto, @MappingTarget Publisher entity);
}
