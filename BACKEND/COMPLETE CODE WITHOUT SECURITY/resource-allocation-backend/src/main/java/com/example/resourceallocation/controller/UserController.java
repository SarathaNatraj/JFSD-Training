package com.example.resourceallocation.controller;
import com.example.resourceallocation.dto.CreateUserRequest;
import com.example.resourceallocation.model.*;
import com.example.resourceallocation.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/users")
public class UserController {
 private final UserRepository users;
 public UserController(UserRepository users){this.users=users;}
 @PostMapping public AppUser create(@Valid @RequestBody CreateUserRequest req){
  if(users.existsByEmail(req.email())) throw new IllegalStateException("Email already exists");
  return users.save(new AppUser(req.name(),req.email(),req.role()==null?Role.USER:req.role()));
 }
 @GetMapping public List<AppUser> all(){return users.findAll();}
}
