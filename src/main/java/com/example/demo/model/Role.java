package com.example.demo.model;
public enum Role {
 ADMIN("Has full access"),
 USER("Has limited access"),
 GUEST("Read-only access");

 private final String description;
 Role(String description){this.description=description;}
 public String getDescription(){return description;}
}
