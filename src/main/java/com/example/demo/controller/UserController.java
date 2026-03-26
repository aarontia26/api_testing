package com.example.demo.controller;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import com.example.demo.service.TokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

 private final UserService userService;
 private final TokenService tokenService;

 public UserController(UserService userService,TokenService tokenService){
  this.userService=userService;
  this.tokenService=tokenService;
 }

 private boolean unauthorized(String token){
  return token==null || !tokenService.isValid(token);
 }

 @GetMapping("/users")
 public ResponseEntity<?> getUsers(@RequestHeader(value="Authorization",required=false) String token){
  if(unauthorized(token)) return ResponseEntity.status(401).body("Unauthorized");
  return ResponseEntity.ok(userService.getAllUsers());
 }

 @PostMapping("/users")
 public ResponseEntity<?> create(@RequestHeader(value="Authorization",required=false) String token,
                                 @RequestBody User user){
  if(unauthorized(token)) return ResponseEntity.status(401).body("Unauthorized");
  return ResponseEntity.status(201).body(userService.createUser(user));
 }

 @PutMapping("/users/{id}")
 public ResponseEntity<?> update(@RequestHeader(value="Authorization",required=false) String token,
                                 @PathVariable Long id,@RequestBody User user){
  if(unauthorized(token)) return ResponseEntity.status(401).body("Unauthorized");
  User u=userService.updateUser(id,user);
  if(u==null) return ResponseEntity.status(404).body("Not found");
  return ResponseEntity.ok(u);
 }

 @DeleteMapping("/users/{id}")
 public ResponseEntity<?> delete(@RequestHeader(value="Authorization",required=false) String token,
                                 @PathVariable Long id){
  if(unauthorized(token)) return ResponseEntity.status(401).body("Unauthorized");
  if(!userService.deleteUser(id)) return ResponseEntity.status(404).body("Not found");
  return ResponseEntity.noContent().build();
 }

 @GetMapping("/roles")
 public ResponseEntity<?> roles(@RequestHeader(value="Authorization",required=false) String token){
  if(unauthorized(token)) return ResponseEntity.status(401).body("Unauthorized");
  return ResponseEntity.ok(userService.getAllRoles());
 }
}
