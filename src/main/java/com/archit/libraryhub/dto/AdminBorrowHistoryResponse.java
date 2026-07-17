package com.archit.libraryhub.dto;

import java.time.LocalDate;

public class AdminBorrowHistoryResponse {

    private String userName;
    private String userEmail;
    private String title;
    private String author;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private boolean returned;

    public AdminBorrowHistoryResponse() {
    }

    public AdminBorrowHistoryResponse(String userName, String userEmail, String title, String author, LocalDate borrowDate, LocalDate returnDate, boolean returned) {
        this.userName = userName;
        this.userEmail = userEmail;
        this.title = title;
        this.author = author;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.returned = returned;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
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
