package com.archit.libraryhub.service;

import com.archit.libraryhub.dto.*;
import com.archit.libraryhub.entity.Book;
import com.archit.libraryhub.entity.BorrowRecord;
import com.archit.libraryhub.entity.User;
import com.archit.libraryhub.exception.BadRequestException;
import com.archit.libraryhub.exception.ResourceNotFoundException;
import com.archit.libraryhub.repository.BookRepository;
import com.archit.libraryhub.repository.BorrowRecordRepository;
import com.archit.libraryhub.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Service
public class BorrowingService {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final BorrowRecordRepository borrowRecordRepository;


    public BorrowingService(UserRepository userRepository, BookRepository bookRepository, BorrowRecordRepository borrowRecordRepository) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.borrowRecordRepository = borrowRecordRepository;
    }

    @Transactional
    public BorrowBookResponse borrowBook(BorrowRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found"));

        if (borrowRecordRepository
                .findByUserAndBookAndReturnedFalse(user, book)
                .isPresent()) {

            throw new BadRequestException(
                    "Book already borrowed by this user"
            );
        }

        if (book.getAvailableCopies() == 0) {
            throw new BadRequestException(
                    "Book is currently unavailable"
            );
        }


        BorrowRecord borrowRecord = new BorrowRecord();

        borrowRecord.setUser(user);
        borrowRecord.setBook(book);

        borrowRecord.setBorrowDate(LocalDate.now());

        borrowRecord.setReturned(false);

        borrowRecord.setReturnDate(null);

        book.setAvailableCopies(book.getAvailableCopies()-1);

        bookRepository.save(book);

        borrowRecordRepository.save(borrowRecord);

        BorrowBookResponse response = new BorrowBookResponse();

        response.setMessage("Book borrowed successfully");
        response.setBorrowDate(borrowRecord.getBorrowDate());
        response.setBook(mapToBorrowedBook(book));

        return response;
    }

    @Transactional
    public ReturnBookResponse returnBook(BorrowRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Book not found"));

        BorrowRecord borrowRecord = borrowRecordRepository
                .findByUserAndBookAndReturnedFalse(user, book)
                .orElseThrow(() ->
                        new BadRequestException(
                                "This book is not currently borrowed by the user"));

        borrowRecord.setReturned(true);

        borrowRecord.setReturnDate(LocalDate.now());

        book.setAvailableCopies(book.getAvailableCopies() + 1);

        bookRepository.save(book);

        borrowRecordRepository.save(borrowRecord);

        ReturnBookResponse response = new ReturnBookResponse();

        response.setMessage("Book returned successfully");
        response.setReturnDate(borrowRecord.getReturnDate());
        response.setBook(mapToReturnedBook(book));

        return response;

    }

    private BorrowedBookResponse mapToBorrowedBook(Book book) {

        BorrowedBookResponse response = new BorrowedBookResponse();

        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setIsbn(book.getIsbn());

        return response;
    }

    private ReturnedBookResponse mapToReturnedBook(Book book) {

        ReturnedBookResponse response = new ReturnedBookResponse();

        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setIsbn(book.getIsbn());

        return response;
    }


    public List<BorrowHistoryResponse> getBorrowHistory() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        User user = (User) authentication.getPrincipal();

        List<BorrowRecord> borrowRecords =
                borrowRecordRepository.findByUser(user);

        List<BorrowHistoryResponse> response = new ArrayList<>();

        for (BorrowRecord borrowRecord : borrowRecords) {

            response.add(mapToBorrowHistoryResponse(borrowRecord));

        }

        return response;

    }


    private BorrowHistoryResponse mapToBorrowHistoryResponse(BorrowRecord borrowRecord) {

        BorrowHistoryResponse response = new BorrowHistoryResponse();

        response.setTitle(borrowRecord.getBook().getTitle());
        response.setAuthor(borrowRecord.getBook().getAuthor());
        response.setBorrowDate(borrowRecord.getBorrowDate());
        response.setReturnDate(borrowRecord.getReturnDate());
        response.setReturned(borrowRecord.isReturned());

        return response;
    }

    public List<AdminBorrowHistoryResponse> getAllBorrowRecords() {

        List<BorrowRecord> borrowRecords = borrowRecordRepository.findAll();

        List<AdminBorrowHistoryResponse> response = new ArrayList<>();

        for (BorrowRecord borrowRecord : borrowRecords) {

            response.add(mapToAdminBorrowHistoryResponse(borrowRecord));

        }

        return response;

    }

    private AdminBorrowHistoryResponse mapToAdminBorrowHistoryResponse(BorrowRecord borrowRecord) {

        AdminBorrowHistoryResponse response = new AdminBorrowHistoryResponse();

        response.setUserName(borrowRecord.getUser().getName());
        response.setUserEmail(borrowRecord.getUser().getEmail());

        response.setTitle(borrowRecord.getBook().getTitle());
        response.setAuthor(borrowRecord.getBook().getAuthor());

        response.setBorrowDate(borrowRecord.getBorrowDate());
        response.setReturnDate(borrowRecord.getReturnDate());

        response.setReturned(borrowRecord.isReturned());

        return response;
    }

}
