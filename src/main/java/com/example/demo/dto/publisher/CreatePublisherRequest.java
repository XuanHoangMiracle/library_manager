package com.example.demo.dto.publisher;

import com.example.demo.constant.FieldLength;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.io.File;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreatePublisherRequest {
    @NotBlank(message = "Publisher name is required")
    @Size(max = FieldLength.PUBLISHER_NAME_MAX_LENGHT)
    String name;

    @Size(max = FieldLength.PUBLISHER_ADDRESS_MAX_LENGHT)
    String address;
}
