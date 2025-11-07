package com.example.demo.dto.book;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
import java.util.UUID;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookResponse {
    UUID id;
    String title;
    Instant publicationYear;
    String language;
    String edition;
    Integer quantity;
    @JsonProperty("publisher_id")
    UUID publisherId;
}
