package com.example.demo.dto.book;

import com.example.demo.constant.FieldLength;
import com.example.demo.constant.LengthStaff;
import jakarta.validation.constraints.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
import java.util.UUID;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateBookRequest {
    @NotBlank
    @Size(max = FieldLength.BOOK_TITLE_MAX_LENGTH)
    String title;

    @PastOrPresent(message = "Publication year cannot the future")
    Instant publicationYear;

    @Size(max = FieldLength.BOOK_LANGUAGE_MAX_LENGTH)
    String language;

    @Size(max = FieldLength.BOOK_EDITION_MAX_LENGHT)
    String edition;

    @NotNull
    @Min(value = 0)
    Integer quantity;

    @NotNull(message = "Publisher ID is required")
    UUID publisher_id;
}
