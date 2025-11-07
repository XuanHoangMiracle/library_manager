package com.example.demo.dto.book;

import com.example.demo.constant.FieldLength;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookUpdate {
    @NotBlank
    @Size(min = 3, max = FieldLength.BOOK_TITLE_MAX_LENGTH, message = "Title must be between 3 and {max} characters")
    String title;

    @PastOrPresent(message = "Publication date cannot be in the future")
    Instant publication_year;

    @Size(max = FieldLength.BOOK_LANGUAGE_MAX_LENGTH, message = "Language must not exceed {max} characters")
    String language;

    @Size(max = FieldLength.BOOK_EDITION_MAX_LENGHT, message = "Edition must not exceed {max} characters")
    String edition;

    @Min(value = 0, message = "Quantity khong the am")
    Integer quantity;

    UUID publisherId;
}
