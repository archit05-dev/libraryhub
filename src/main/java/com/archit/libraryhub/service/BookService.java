package com.archit.libraryhub.service;

import com.archit.libraryhub.dto.DeleteBookResponse;
import com.archit.libraryhub.dto.DeletedBookResponse;
import com.archit.libraryhub.exception.BadRequestException;
import com.archit.libraryhub.exception.DuplicateResourceException;
import com.archit.libraryhub.exception.ResourceNotFoundException;
import com.archit.libraryhub.repository.BookRepository;
import org.springframework.stereotype.Service;

import com.archit.libraryhub.dto.BookRequest;
import com.archit.libraryhub.dto.BookResponse;
import com.archit.libraryhub.entity.Book;

import java.util.List;
import java.util.ArrayList;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookResponse addBook(BookRequest request) {
        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new DuplicateResourceException("Book with this ISBN already exists");
        }

        Book book = new Book();

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setIsbn(request.getIsbn());
        book.setCategory(request.getCategory());
        book.setTotalCopies(request.getTotalCopies());
        book.setAvailableCopies(request.getTotalCopies());

        Book savedBook = bookRepository.save(book);

        return mapToResponse(savedBook);

    }

    public List<BookResponse> getAllBooks() {

        List<Book> books = bookRepository.findAll();

        List<BookResponse> response = new ArrayList<>();

        for (Book book : books) {
            response.add(mapToResponse(book));
        }

        return response;
    }

    private BookResponse mapToResponse(Book book) {

        BookResponse response = new BookResponse();

        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setIsbn(book.getIsbn());
        response.setCategory(book.getCategory());
        response.setTotalCopies(book.getTotalCopies());
        response.setAvailableCopies(book.getAvailableCopies());

        return response;
    }


    public BookResponse getBookById(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        return mapToResponse(book);
    }

    public BookResponse updateBook(Long id, BookRequest request) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        int borrowedCopies = book.getTotalCopies() - book.getAvailableCopies();

        if (request.getTotalCopies() < borrowedCopies) {
            throw new BadRequestException("Cannot reduce total copies below borrowed copies");
        }

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());

        if (!book.getIsbn().equals(request.getIsbn())
                && bookRepository.existsByIsbn(request.getIsbn())) {
            throw new DuplicateResourceException("Book with this ISBN already exists");
        }
        book.setIsbn(request.getIsbn());


        book.setCategory(request.getCategory());

        book.setTotalCopies(request.getTotalCopies());

        book.setAvailableCopies(
                request.getTotalCopies() - borrowedCopies
        );

        Book updatedBook = bookRepository.save(book);

        return mapToResponse(updatedBook);

    }

    public DeleteBookResponse deleteBook(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        int borrowedCopies = book.getTotalCopies() - book.getAvailableCopies();

        if (borrowedCopies > 0) {
            throw new BadRequestException("Cannot delete book while copies are borrowed");
        }

        DeletedBookResponse deletedBook = mapToDeletedBook(book);

        bookRepository.delete(book);

        return new DeleteBookResponse(
                "Book deleted successfully",
                deletedBook
        );
    }


        private DeletedBookResponse mapToDeletedBook(Book book) {

            DeletedBookResponse response = new DeletedBookResponse();

            response.setId(book.getId());
            response.setTitle(book.getTitle());
            response.setAuthor(book.getAuthor());
            response.setIsbn(book.getIsbn());

            return response;
        }

    public List<BookResponse> searchBooks(String keyword) {

        List<Book> books =
                bookRepository
                        .findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrCategoryContainingIgnoreCase(
                                keyword,
                                keyword,
                                keyword
                        );

        List<BookResponse> response = new ArrayList<>();

        for (Book book : books) {
            response.add(mapToResponse(book));
        }

        return response;
    }

}