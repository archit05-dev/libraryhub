package com.archit.libraryhub.dto;

public class DeleteBookResponse {

    private String message;
    private DeletedBookResponse book;

    public DeleteBookResponse() {
    }

    public DeleteBookResponse(String message, DeletedBookResponse book) {
        this.message = message;
        this.book = book;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public DeletedBookResponse getBook() {
        return book;
    }

    public void setBook(DeletedBookResponse book) {
        this.book = book;
    }
}