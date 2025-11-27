package com.moviebooking.user_service.service;
import com.moviebooking.user_service.data.User;
import com.moviebooking.user_service.data.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /**
     * Register a new user
     */
    public User registerUser(User user) {
        // Check if email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists: " + user.getEmail());
        }

        // Set default status based on role
        if (user.getRole() == User.UserRole.THEATER_MANAGER) {
            user.setStatus(User.UserStatus.PENDING); // Theater managers need approval
        } else {
            user.setStatus(User.UserStatus.APPROVED); // Customers are auto-approved
        }

        // Save user
        return userRepository.save(user);
    }

    /**
     * Login user (simple email/password check)
     */
    public User loginUser(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);

        if (userOpt.isEmpty()) {
            throw new RuntimeException("User not found with email: " + email);
        }

        User user = userOpt.get();

        // Simple password check (in real app, use hashing)
        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        // Check if user is approved
        if (user.getStatus() != User.UserStatus.APPROVED) {
            throw new RuntimeException("User account is not approved. Status: " + user.getStatus());
        }

        return user;
    }

    /**
     * Get user by ID
     */
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
    }


    /**
     * Update user profile
     */
    public User updateUser(Long userId, User updatedUser) {
        User existingUser = getUserById(userId);

        // Update allowed fields
        if (updatedUser.getName() != null) {
            existingUser.setName(updatedUser.getName());
        }
        if (updatedUser.getPhone() != null) {
            existingUser.setPhone(updatedUser.getPhone());
        }
        if (updatedUser.getPassword() != null) {
            existingUser.setPassword(updatedUser.getPassword());
        }

        return userRepository.save(existingUser);
    }


}
