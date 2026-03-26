package com.example.demo.service;
import com.example.demo.model.User;
import com.example.demo.model.Role;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService {
 private final Map<Long,User> users=new HashMap<>();
 private Long idCounter=1L;

 public List<User> getAllUsers(){ return new ArrayList<>(users.values()); }
 public User getUserById(Long id){ return users.get(id); }

 public User createUser(User user){
  user.setId(idCounter++);
  users.put(user.getId(),user);
  return user;
 }

 public User updateUser(Long id,User user){
  if(!users.containsKey(id)) return null;
  user.setId(id);
  users.put(id,user);
  return user;
 }

 public boolean deleteUser(Long id){
  return users.remove(id)!=null;
 }

 public Role[] getAllRoles(){ return Role.values(); }
}
