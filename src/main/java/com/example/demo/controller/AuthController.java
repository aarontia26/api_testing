package com.example.demo.controller;
import com.example.demo.model.AuthToken;
import com.example.demo.service.TokenService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {
 private final TokenService tokenService;
 public AuthController(TokenService tokenService){
  this.tokenService=tokenService;
 }

 @GetMapping("/token")
 public AuthToken generate(){
  return tokenService.generateToken();
 }
}
