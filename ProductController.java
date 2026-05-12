package com.techshop.controller;

import com.techshop.model.Product;
import com.techshop.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shop/products") // შენს Swagger-ის სურათზე ზუსტად ეს მისამართი ეწერა
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    // n8n AI გამოიყენებს ამ API-ს პროდუქტების სანახავად
    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/brand/{brand_name}")
    public List<Product> getProductsByBrand(@PathVariable String brand_name) {
        return productRepository.findByBrand(brand_name);
    }
}