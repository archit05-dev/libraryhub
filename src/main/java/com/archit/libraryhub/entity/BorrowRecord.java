package com.archit.libraryhub.entity;


import jakarta.persistence.*;


import java.time.LocalDate;

@Entity
@Table(name = "borrow_records")
public class BorrowRecord {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name="user_id" , nullable = false)
    private User user;


    @ManyToOne
    @JoinColumn(name="book_id" , nullable = false)
    private Book book;


    @Column(nullable = false)
    private LocalDate borrowDate;


    private LocalDate returnDate;


    @Column(nullable = false)
    private boolean returned;


    public BorrowRecord() {
    }


    public BorrowRecord(Long id, User user, Book book, LocalDate borrowDate, LocalDate returnDate, boolean returned) {
        this.id = id;
        this.user = user;
        this.book = book;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.returned = returned;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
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