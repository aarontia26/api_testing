package com.example.demo.model;
import java.time.LocalDateTime;

public class AuthToken {
 private String token;
 private LocalDateTime expiryTime;

 public AuthToken(String token, LocalDateTime expiryTime){
  this.token=token; this.expiryTime=expiryTime;
 }
 public String getToken(){return token;}
 public LocalDateTime getExpiryTime(){return expiryTime;}
 public boolean isExpired(){
  return LocalDateTime.now().isAfter(expiryTime);
 }
}
