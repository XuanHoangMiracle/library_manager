package com.example.demo.dto.publisher;

import com.example.demo.constant.FieldLength;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdatePublisherRequest {
    @Size(max = FieldLength.PUBLISHER_NAME_MAX_LENGHT)
    String name;

    @Size(max = FieldLength.PUBLISHER_ADDRESS_MAX_LENGHT)
    String address;
}
