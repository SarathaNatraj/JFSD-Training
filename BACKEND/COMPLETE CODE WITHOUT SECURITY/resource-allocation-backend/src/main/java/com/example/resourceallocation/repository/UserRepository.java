package com.example.resourceallocation.repository;
import com.example.resourceallocation.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<AppUser,Long> { boolean existsByEmail(String email); }
