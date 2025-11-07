package com.example.demo.mapper;

import com.example.demo.dto.book.BookResponse;
import com.example.demo.dto.book.BookUpdate;
import com.example.demo.dto.book.CreateBookRequest;
import com.example.demo.model.Book;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface IBookMapper {
    @Mapping(target = "book_id", ignore = true)
    @Mapping(target = "publisher", ignore = true)
    @Mapping(source = "publicationYear", target = "publication")
    Book toEntity(CreateBookRequest request);

    @Mapping(source = "book_id", target = "id")
    @Mapping(source = "publication", target = "publicationYear")
    @Mapping(source = "publisher.publisher_id", target = "publisherId")
    BookResponse toResponse(Book entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "book_id", ignore = true)
    @Mapping(target = "publisher", ignore = true)
    @Mapping(source = "publication_year", target = "publication")
    void updateEntityFromDto(BookUpdate dto, @MappingTarget Book entity);
}
