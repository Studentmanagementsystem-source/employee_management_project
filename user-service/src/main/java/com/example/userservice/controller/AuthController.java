package com.example.userservice.controller;

import com.example.userservice.model.AuthRequest;
import com.example.userservice.model.AuthResponse;
import com.example.userservice.model.UserDto;
import com.example.userservice.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * Controller exposing registration and login endpoints.
 */
@RestController
@RequestMapping("/users")
@Validated
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }

    /**
     * Register a new user.
     */
    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@Valid @RequestBody UserDto dto){
        logger.info("Register attempt for username={}", dto.getUsername());
        UserDto saved = userService.register(dto);
        logger.info("User registered with id={}", saved.getId());
        return ResponseEntity.ok(saved);
    }

    /**
     * Login user and return JWT token.
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request){
        logger.info("Login attempt for username={}", request.getUsername());
        String token = userService.login(request.getUsername(), request.getPassword());
        logger.info("Login successful for username={}", request.getUsername());
        return ResponseEntity.ok(new AuthResponse(token));
    }

    /**
     * Demo profile endpoint. In a real setup, username comes from SecurityContext.
     */
    @GetMapping("/profile")
    public ResponseEntity<UserDto> profile(@RequestHeader("X-USERNAME") String username){
        logger.debug("Profile requested for {}", username);
        UserDto dto = userService.findByUsername(username);
        return ResponseEntity.ok(dto);
    }
}
