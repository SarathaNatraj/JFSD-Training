package com.example.resourceallocation.service;
import com.example.resourceallocation.dto.*;
import com.example.resourceallocation.model.*;
import com.example.resourceallocation.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AllocationService {
 private final AllocationRepository allocations; private final ResourceRepository resources; private final UserRepository users;
 public AllocationService(AllocationRepository a,ResourceRepository r,UserRepository u){allocations=a;resources=r;users=u;}

 @Transactional
 public AllocationRequest request(AllocationCreateRequest req){
  AppUser user=users.findById(req.userId()).orElseThrow(()->new IllegalArgumentException("User not found"));
  Resource resource=resources.findByIdForUpdate(req.resourceId()).orElseThrow(()->new IllegalArgumentException("Resource not found"));
  if(resource.getStatus()==ResourceStatus.ALLOCATED ||
     allocations.existsByResourceIdAndStatus(resource.getId(),AllocationStatus.PENDING))
   throw new IllegalStateException("Resource is already allocated or has a pending request");
  return allocations.save(new AllocationRequest(resource,user));
 }
 @Transactional
 public AllocationRequest approve(Long id, String comment){
  AllocationRequest request=allocations.findById(id).orElseThrow(()->new IllegalArgumentException("Allocation request not found"));
  Resource resource=resources.findByIdForUpdate(request.getResource().getId()).orElseThrow();
  if(request.getStatus()!=AllocationStatus.PENDING) throw new IllegalStateException("Request is already processed");
  if(resource.getStatus()==ResourceStatus.ALLOCATED) throw new IllegalStateException("Resource is already allocated");
  resource.setStatus(ResourceStatus.ALLOCATED);
  request.setStatus(AllocationStatus.APPROVED); request.setDecidedAt(LocalDateTime.now()); request.setAdminComment(comment);
  return request;
 }
 @Transactional
 public AllocationRequest reject(Long id,String comment){
  AllocationRequest request=allocations.findById(id).orElseThrow(()->new IllegalArgumentException("Allocation request not found"));
  if(request.getStatus()!=AllocationStatus.PENDING) throw new IllegalStateException("Request is already processed");
  request.setStatus(AllocationStatus.REJECTED); request.setDecidedAt(LocalDateTime.now()); request.setAdminComment(comment);
  return request;
 }
 public List<AllocationRequest> all(){return allocations.findAllByOrderByRequestedAtDesc();}
 public List<AllocationRequest> byUser(Long userId){return allocations.findByUserIdOrderByRequestedAtDesc(userId);}
}
