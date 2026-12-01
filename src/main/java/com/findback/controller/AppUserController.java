package com.findback.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.findback.dto.LoginRequest;
import com.findback.dto.RegisterRequest;
import com.findback.service.AppUserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AppUserController {

    @Autowired
    private AppUserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(
            @Valid @RequestBody RegisterRequest request) {

        String response = userService.registerUser(request);

        if (response.equals("Email already registered")) {
            return ResponseEntity.badRequest().body(response);
        }

        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(
            @Valid @RequestBody LoginRequest request) {

        String response = userService.loginUser(request);

        if (response.equals("Email not registered") ||
        	    response.equals("Invalid password")) {
        	    return ResponseEntity.badRequest().body(response);
        	}

        	return ResponseEntity.ok(response);
    }
}