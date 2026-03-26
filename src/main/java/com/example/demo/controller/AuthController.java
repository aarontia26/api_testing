package com.example.demo.controller;

import com.example.demo.model.AuthToken;
import com.example.demo.model.LoginRequest;
import com.example.demo.service.TokenService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {

 private final TokenService tokenService;

 public AuthController(TokenService tokenService) {
  this.tokenService = tokenService;
 }

 @PostMapping("/login")
 public ResponseEntity<?> login(@RequestBody LoginRequest request) {

  // 🔴 VALIDATION: required fields
  if (request.getUsername() == null || request.getUsername().isBlank()) {
   return ResponseEntity.badRequest().body("Username is required");
  }

  if (request.getPassword() == null || request.getPassword().isBlank()) {
   return ResponseEntity.badRequest().body("Password is required");
  }

  // 🔴 VALIDATION: check credentials
  if (!request.getUsername().equals("admin") ||
          !request.getPassword().equals("password")) {

   return ResponseEntity.status(401).body("Invalid username or password");
  }

  // ✅ SUCCESS → generate token
  AuthToken token = tokenService.generateToken();

  return ResponseEntity.ok(token);
 }
}