package com.example.demo.service;
import com.example.demo.model.AuthToken;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class TokenService {
 private final Map<String,AuthToken> tokens=new HashMap<>();

 public AuthToken generateToken(){
  String val=UUID.randomUUID().toString();
  AuthToken token=new AuthToken(val, LocalDateTime.now().plusMinutes(1));
  tokens.put(val,token);
  return token;
 }

 public boolean isValid(String val){
  AuthToken t=tokens.get(val);
  if(t==null) return false;
  if(t.isExpired()){
   tokens.remove(val);
   return false;
  }
  return true;
 }
}
