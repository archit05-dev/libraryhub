package com.archit.libraryhub.entity;


import com.archit.libraryhub.enums.Role;
import jakarta.persistence.*;

@Entity
@Table(name="users")
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String name;


    @Column(unique = true , nullable = false)
    private String email;


    @Column(nullable = false)
    private String password;


    @Enumerated(EnumType.STRING)
    private Role role;
}
