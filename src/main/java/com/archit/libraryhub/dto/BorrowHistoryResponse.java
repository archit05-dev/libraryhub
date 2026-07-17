package com.archit.libraryhub.dto;

import java.time.LocalDate;

public class BorrowHistoryResponse {

    private String title;
    private String author;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private boolean returned;

    public BorrowHistoryResponse() {
    }

    public BorrowHistoryResponse(String title, String author, LocalDate borrowDate, LocalDate returnDate, boolean returned) {
        this.title = title;
        this.author = author;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.returned = returned;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }
}
