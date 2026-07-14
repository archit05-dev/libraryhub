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
}