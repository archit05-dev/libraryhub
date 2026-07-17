package com.archit.libraryhub.dto;

import java.time.LocalDate;

public class ReturnBookResponse {

    private String message;

    private LocalDate returnDate;

    private ReturnedBookResponse book;

    public ReturnBookResponse() {
    }

    public ReturnBookResponse(String message, LocalDate returnDate, ReturnedBookResponse book) {
        this.message = message;
        this.returnDate = returnDate;
        this.book = book;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public ReturnedBookResponse getBook() {
        return book;
    }

    public void setBook(ReturnedBookResponse book) {
        this.book = book;
    }
}
