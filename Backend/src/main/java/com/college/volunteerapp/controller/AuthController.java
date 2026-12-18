package com.college.volunteerapp.controller;

import com.college.volunteerapp.dto.ApiResponse;
import com.college.volunteerapp.dto.LoginRequest;
import com.college.volunteerapp.dto.SignupRequest;
import com.college.volunteerapp.dto.UserResponse;
import com.college.volunteerapp.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")  // Allow all for college project frontend
public class AuthController {

    private final AuthService authService;

    /**
     * POST /api/auth/signup
     * Body: { name, email, password, phone, address, role: "VOLUNTEER" | "SENIOR_CITIZEN" }
     */
    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<UserResponse>> signup(@Valid @RequestBody SignupRequest request) {
        UserResponse user = authService.signup(request);
        return ResponseEntity.ok(ApiResponse.success("Account created successfully", user));
    }

    /**
     * POST /api/auth/login
     * Body: { email, password }
     * Returns: user object (id, name, email, role, phone) — use id for subsequent requests
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserResponse>> login(@Valid @RequestBody LoginRequest request) {
        UserResponse user = authService.login(request);
        return ResponseEntity.ok(ApiResponse.success("Login successful", user));
    }
}
