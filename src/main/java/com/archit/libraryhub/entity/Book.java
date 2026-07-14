package com.archit.libraryhub.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String title;


    @Column(nullable = false)
    private String author;


    @Column(nullable = false, unique = true)
    private String isbn;


    @Column(nullable = false)
    private String category;


    @Column(nullable = false)
    private Integer totalCopies;


    @Column(nullable = false)
    private Integer availableCopies;

}
