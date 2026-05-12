package com.techshop.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private Integer age;
    private String gender;
    
    @Column(unique = true)
    private String email;
    private String password;
    
    private String address;
    private String phone;
    private String zipcode;
    private String avatar;

   
}