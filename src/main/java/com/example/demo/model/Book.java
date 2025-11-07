package com.example.demo.model;

import com.example.demo.constant.FieldLength;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "books")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString(exclude = "publisher")
public class Book {
    @Id
    @Column(name = "book_id",updatable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID book_id;

    @Column(name = "title",nullable = false,length = FieldLength.BOOK_TITLE_MAX_LENGTH)
    String title;

    @Column(name = "publication")
    Instant publication;

    @Column(name = "language",length = FieldLength.BOOK_LANGUAGE_MAX_LENGTH)
    String language;

    @Column(name = "edition",length = FieldLength.BOOK_EDITION_MAX_LENGHT)
    String edition;

    @Column(name = "quantity",nullable = false)
    Integer quantity;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "publisher_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_book_publisher"))
    @JsonBackReference
    Publisher publisher;
}
