package com.example.demo.dto.publisher;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.util.UUID;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PublisherResponse {
    @JsonProperty("publisher_id")
    UUID publisherId;
    String name;
    String address;
}
