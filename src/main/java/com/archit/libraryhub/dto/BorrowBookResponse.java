package com.archit.libraryhub.dto;

import java.time.LocalDate;

public class BorrowBookResponse {

    private String message;

    private LocalDate borrowDate;

    private BorrowedBookResponse book;

    public BorrowBookResponse() {
    }

    public BorrowBookResponse(String message, LocalDate borrowDate, BorrowedBookResponse book) {
        this.message = message;
        this.borrowDate = borrowDate;
        this.book = book;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public BorrowedBookResponse getBook() {
        return book;
    }

    public void setBook(BorrowedBookResponse book) {
        this.book = book;
    }
}
