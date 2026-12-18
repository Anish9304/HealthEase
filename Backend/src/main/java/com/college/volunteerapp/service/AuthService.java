package com.college.volunteerapp.service;

import com.college.volunteerapp.dto.LoginRequest;
import com.college.volunteerapp.dto.SignupRequest;
import com.college.volunteerapp.dto.UserResponse;
import com.college.volunteerapp.model.User;
import com.college.volunteerapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    /**
     * Register a new user (volunteer or senior citizen).
     * Password stored as plain text for now — swap in BCrypt when adding Spring Security.
     */
    public UserResponse signup(SignupRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered: " + request.getEmail());
        }

        User user =new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setAddress(request.getAddress());
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());
        user.setName(request.getName());

        User saved = userRepository.save(user);
        return UserResponse.from(saved);
    }

    /**
     * Simple login — checks email + plain-text password against DB.
     * When you add Spring Security, replace this with proper authentication.
     */
    public UserResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("No account found with email: " + request.getEmail()));

        // Plain text comparison — TODO: replace with BCrypt when adding Security
        if (!user.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Incorrect password");
        }

        return UserResponse.from(user);
    }
}
