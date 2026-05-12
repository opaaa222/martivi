package com.techshop.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String brand;
    private Double price;
    private Double discountPercentage;
    private Double rating;
    
    @ElementCollection
    private List<String> images;

    // Getters და Setters
}