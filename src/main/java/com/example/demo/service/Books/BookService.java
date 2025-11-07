package com.example.demo.service.Books;

import com.example.demo.dto.book.BookResponse;
import com.example.demo.dto.book.BookUpdate;
import com.example.demo.dto.book.CreateBookRequest;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.IDNotFoundException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.IBookMapper;
import com.example.demo.model.Book;
import com.example.demo.model.Publisher;
import com.example.demo.repository.BookRepository;
import com.example.demo.repository.PublisherRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class BookService implements IBookService {

    private final BookRepository bookRepository;
    private final PublisherRepository publisherRepository;
    private final IBookMapper bookMapper;

    @Override
    @Transactional(readOnly = true)
    public Page<Book> getAllBooks(Pageable pageable) {
        Page<Book> books = bookRepository.findAll(pageable);
        return books;
    }

    @Override
    public Book getBookById(UUID id) {
        Optional<Book> bookOpt = bookRepository.findById(id);
        if (bookOpt.isPresent()) {
            return bookOpt.get();
        }
        throw new IDNotFoundException("Id not found");
    }

    @Override
    public BookResponse createBook(CreateBookRequest request) {
        log.info("Creating book with title: {}", request.getTitle());

        if (bookRepository.existsByTitle(request.getTitle())) {
            throw new DuplicateResourceException(
                    "Book already exists with title: " + request.getTitle());
        }

        Publisher publisher = publisherRepository.findById(request.getPublisher_id())
                .orElseThrow(() -> new IDNotFoundException(
                        "Publisher not found with id: " + request.getPublisher_id()));

        Book book = bookMapper.toEntity(request);
        book.setPublisher(publisher);

        Book savedBook = bookRepository.save(book);

        log.info("Book created successfully with id: {}", savedBook.getBook_id());
        return bookMapper.toResponse(savedBook);
    }

    @Override
    public BookResponse updateBook(UUID id, BookUpdate request) {
        log.info("Updating book with id: {}", id);

        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Book not found with id: " + id));

        if (request.getTitle() != null
                && !existingBook.getTitle().equals(request.getTitle())
                && bookRepository.existsByTitle(request.getTitle())) {
            throw new DuplicateResourceException(
                    "Book already exists with title: " + request.getTitle());
        }

        if (request.getPublisherId() != null
                && !existingBook.getPublisher().getPublisher_id().equals(request.getPublisherId())) {
            Publisher newPublisher = publisherRepository.findById(request.getPublisherId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Publisher not found with id: " + request.getPublisherId()));
            existingBook.setPublisher(newPublisher);
        }

        bookMapper.updateEntityFromDto(request, existingBook);

        Book updatedBook = bookRepository.save(existingBook);

        log.info("Book updated successfully with id: {}", id);
        return bookMapper.toResponse(updatedBook);
    }

    @Override
    public void deleteBook(UUID id) {
        log.info("Deleting book with id: {}", id);

        if (!bookRepository.existsById(id)) {
            throw new IDNotFoundException(
                    "Book not found with id: " + id);
        }

        bookRepository.deleteById(id);

        log.info("Book deleted successfully with id: {}", id);
    }
}
