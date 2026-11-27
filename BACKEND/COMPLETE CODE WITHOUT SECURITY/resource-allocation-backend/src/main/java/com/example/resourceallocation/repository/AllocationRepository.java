package com.example.resourceallocation.repository;
import com.example.resourceallocation.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AllocationRepository extends JpaRepository<AllocationRequest,Long> {
 List<AllocationRequest> findByUserIdOrderByRequestedAtDesc(Long userId);
 List<AllocationRequest> findAllByOrderByRequestedAtDesc();
 boolean existsByResourceIdAndStatus(Long resourceId, AllocationStatus status);
}
