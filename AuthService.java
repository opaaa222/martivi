package com.techshop.service;

import com.techshop.model.User;
import com.techshop.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public User registerUser(User user) {
        // რეალურ პროექტში აქ პაროლი იშიფრება (მაგ: BCrypt)
        return userRepository.save(user);
    }

    public User loginUser(String email, String password) {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null && user.getPassword().equals(password)) {
            return user; // ლოგინი წარმატებულია
        }
        throw new RuntimeException("არასწორი მეილი ან პაროლი");
    }
}