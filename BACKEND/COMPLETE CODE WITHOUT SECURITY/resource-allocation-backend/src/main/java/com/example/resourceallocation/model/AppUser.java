package com.example.resourceallocation.model;
import jakarta.persistence.*;
@Entity
@Table(name="app_users")
public class AppUser {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false, unique=true) private String email;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private Role role = Role.USER;
 public AppUser() {}
 public AppUser(String name,String email,Role role){this.name=name;this.email=email;this.role=role;}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public Role getRole(){return role;} public void setRole(Role v){role=v;}
}
