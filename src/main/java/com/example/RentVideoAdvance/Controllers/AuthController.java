package com.example.RentVideoAdvance.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import com.example.RentVideoAdvance.Config.JwtService;
import com.example.RentVideoAdvance.Dto.AuthRequest;
import com.example.RentVideoAdvance.Dto.AuthResponse;
import com.example.RentVideoAdvance.Dto.RegisterRequest;
import com.example.RentVideoAdvance.Repository.UserRepository;
import com.example.RentVideoAdvance.Services.*;
import com.example.RentVideoAdvance.Services.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired private AuthService authService;
    @Autowired private AuthenticationManager authManager;
    @Autowired private JwtService jwtService;
   @Autowired private UserRepository userRepository;
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(request.email, request.password));
        String token = jwtService.generateToken(request.email, userRepository.findByEmail(request.email).get().getRole());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
