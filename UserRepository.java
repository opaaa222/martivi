package com.techshop.repository;

import com.techshop.model.User;
import com.techshop.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // ეძებს მომხმარებელს მეილით (ლოგინისთვის)
    Optional<User> findByEmail(String email); 
}

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // ეძებს პროდუქტებს ბრენდის მიხედვით
    List<Product> findByBrand(String brand);
}