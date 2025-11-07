package com.example.demo.service.Books;

import com.example.demo.dto.book.BookResponse;
import com.example.demo.dto.book.BookUpdate;
import com.example.demo.dto.book.CreateBookRequest;
import com.example.demo.dto.staff.StaffResponse;
import com.example.demo.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface IBookService {

    Page<Book> getAllBooks(Pageable pageable);

    Book getBookById(UUID id);

    BookResponse createBook(CreateBookRequest request);

    BookResponse updateBook(UUID id, BookUpdate request);

    void deleteBook(UUID id);
}
